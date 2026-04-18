package com.jack.sparrow.govt_exam_prep.service;

import com.jack.sparrow.govt_exam_prep.exception.GovtExamPrepException;
import com.jack.sparrow.govt_exam_prep.model.*;
import com.jack.sparrow.govt_exam_prep.repository.*;
import com.jack.sparrow.govt_exam_prep.util.GovtExamPrepUtility;
import com.jack.sparrow.govt_exam_prep.view.RestModel;
import com.jack.sparrow.govt_exam_prep.view.request.AttemptContestRequest;
import com.jack.sparrow.govt_exam_prep.view.request.CreateContestRequest;
import com.jack.sparrow.govt_exam_prep.view.request.SubmitContestRequest;
import com.jack.sparrow.govt_exam_prep.view.response.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Timestamp;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Service
public class ContestService {

    @Autowired
    private ContestRepository contestRepository;

    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private ContestQuestionRepository contestQuestionRepository;

    @Autowired
    private UserContestRepository userContestRepository;

    @Autowired
    private SolvedQuestionRepository solvedQuestionRepository;

    @Autowired
    private UserSubmissionRepository userSubmissionRepository;

    @Transactional
    public CreateContestResponse createContest(CreateContestRequest createContestObj) {

        validateContestCreation(createContestObj);

        Contest lastContest = contestRepository.getLatestContest();
        List<Question> questionList = new ArrayList<>();

        // GENERAL_APTITUDE, LOGICAL_REASONING, GENERAL_AWARENESS, ENGLISH, MISC
        // GENERAL_APTITUDE
        questionList.addAll(questionRepository.getRandomQuestion(lastContest != null ? lastContest.getContestId() : null,
                "GENERAL_APTITUDE"));

        questionList.addAll(questionRepository.getRandomQuestion(lastContest != null ? lastContest.getContestId() : null,
                "LOGICAL_REASONING"));

        questionList.addAll(questionRepository.getRandomQuestion(lastContest != null ? lastContest.getContestId() : null,
                "GENERAL_AWARENESS"));

        questionList.addAll(questionRepository.getRandomQuestion(lastContest != null ? lastContest.getContestId() : null,
                "ENGLISH"));

        questionList.addAll(questionRepository.getRandomQuestion(lastContest != null ? lastContest.getContestId() : null,
                "MISC"));

        Contest contest = new Contest(Timestamp.valueOf(createContestObj.getStartDate()),
                Timestamp.valueOf(createContestObj.getEndDate()),
                createContestObj.getDuration());

        contestRepository.save(contest);

        List<ContestQuestion> contestQuestionList = new ArrayList<>();
        AtomicInteger questionSeq = new AtomicInteger(1);
        questionList.forEach(question -> contestQuestionList.add(new ContestQuestion(questionSeq.getAndIncrement(),
                contest.getContestId(), question.getQuestionId())));

        contestQuestionRepository.saveAll(contestQuestionList);

        return new CreateContestResponse(contest.getContestId(), contest.getContestName());
    }

    public GetContestResponse getContest() {
        Contest contest = contestRepository.getLatestContest();
        if (contest == null) return null;

        return new GetContestResponse(contest.getContestId(), contest.getContestName(), contest.getContestStartDate(),
                contest.getContestEndDate(), contest.getContestDuration());
    }

    public ContestAttemptedResponse isContestAttempted(long userId, long contestId) {
        List<UserSubmission> userSubmissionList = userSubmissionRepository.findByUserIdAndContestId(userId, contestId);
        return new ContestAttemptedResponse(!userSubmissionList.isEmpty());
    }

    @Transactional
    public RestModel attemptContest(AttemptContestRequest attemptContestObj) {
        validateContestAttempt(attemptContestObj);

        UserContest userContest = new UserContest(new UserContestId(attemptContestObj.getUserId(),
                attemptContestObj.getContestId()), Timestamp.valueOf(attemptContestObj.getStartedAt()));

        userContestRepository.save(userContest);

        return null;
    }

    @Transactional
    public SubmitContestResponse submitContest(SubmitContestRequest submitContestObj) {
        validateSubmission(submitContestObj);

        long userId = submitContestObj.getUserId();
        long contestId = submitContestObj.getContestId();

        UserContest userContest = userContestRepository.findById(new UserContestId(userId,contestId)).get();

        List<SolvedQuestion> solvedQuestions = solvedQuestionRepository.findByUserIdAndContestId(userId, contestId);

        List<SubmitQuestionResponse> submittedQuestionList = new ArrayList<>();
        AtomicInteger totalCorrect = new AtomicInteger();
        AtomicInteger totalIncorrect = new AtomicInteger();
        solvedQuestions.forEach(sq -> {

            if (sq.isCorrect()) totalCorrect.getAndIncrement();
            else totalIncorrect.getAndIncrement();

            SubmitQuestionResponse submittedQ = new SubmitQuestionResponse();
            submittedQ.setQuestionId(sq.getSolvedQuestionId().getQuestionId());
            submittedQ.setContestId(sq.getContestId());
            submittedQ.setUserId(sq.getSolvedQuestionId().getUserId());
            submittedQ.setSelectedOption(sq.getSelectedOption());
            submittedQ.setCorrect(sq.isCorrect());
            submittedQ.setSubmittedDate(sq.getSubmittedAt().toLocalDateTime());
            submittedQuestionList.add(submittedQ);
        });

        double score = totalCorrect.get() - (totalIncorrect.get() * 0.25);

        long timeTaken =
                Duration.between(userContest.getStartedAt().toLocalDateTime(), submitContestObj.getSubmissionTime()).toMinutes();

        UserSubmission userSubmission =
                new UserSubmission(submitContestObj.getUserId(), submitContestObj.getContestId(), totalCorrect.get(),
                        totalIncorrect.get(), score, Timestamp.from(Instant.now()));

        userSubmissionRepository.save(userSubmission);


        return new SubmitContestResponse(submitContestObj.getContestId(),
                submitContestObj.getUserId(), submittedQuestionList, totalCorrect.get(), totalIncorrect.get(), score,
                timeTaken);
    }

    private void validateSubmission(SubmitContestRequest submitContestObj) {
        Optional<Contest> byId = contestRepository.findById(submitContestObj.getContestId());
        if (byId.isEmpty()) {
            throw new GovtExamPrepException("Contest does not exist");
        }

        Contest contest = byId.get();
        if (contest.getContestEndDate().before(new Date())) {
            throw new GovtExamPrepException("Contest has expired. You can no longer submit this contest");
        }

        Optional<UserContest> byIdOp = userContestRepository.findById(new UserContestId(submitContestObj.getUserId(),
                submitContestObj.getContestId()));

        if (byIdOp.isEmpty()) {
            throw new GovtExamPrepException("User has not attempted this contest");
        }

        UserContest userContest = byIdOp.get();

        long timeTaken =
                Duration.between(userContest.getStartedAt().toLocalDateTime(), submitContestObj.getSubmissionTime()).toMinutes();

        if (timeTaken > contest.getContestDuration()) {
            throw new GovtExamPrepException("Contest has expired. You can no longer submit this contest");
        }
    }

    private void validateContestCreation(CreateContestRequest createContestObj) {
        if (createContestObj.getContestName() == null || createContestObj.getContestName().isEmpty()) {
            throw new GovtExamPrepException("Contest name cannot be null or empty");
        }

        if (createContestObj.getStartDate() == null || createContestObj.getEndDate() == null) {
            throw new GovtExamPrepException("Enter valid contest start date and end date");
        }

        if (createContestObj.getStartDate().isBefore(LocalDateTime.now())) {
            throw new GovtExamPrepException("Contest start date cannot be past date");
        }

        if (createContestObj.getStartDate().isAfter(createContestObj.getEndDate())) {
            throw new GovtExamPrepException("Contest start date cannot be after end date");
        }

        if (createContestObj.getDuration() < 0 || createContestObj.getDuration() > 180) {
            throw new GovtExamPrepException("Duration should be between 0 to 3 hours");
        }
    }

    private void validateContestAttempt(AttemptContestRequest attemptContestObj) {

        Optional<Contest> byId = contestRepository.findById(attemptContestObj.getContestId());
        if (byId.isEmpty()) {
            throw new GovtExamPrepException("This contest is not active");
        }

        Contest contest = byId.get();
        if (contest.getContestEndDate().before(Timestamp.from(Instant.now()))){
            throw new GovtExamPrepException("This contest is not active");
        }

        if (contest.getContestStartDate().after(Timestamp.from(Instant.now()))){
            throw new GovtExamPrepException("This contest is not active");
        }

        if (userContestRepository.findById(new UserContestId(attemptContestObj.getUserId(),
                attemptContestObj.getContestId())).isPresent()) {
            throw new GovtExamPrepException("You can only attempt once this contest");
        }
    }
}
