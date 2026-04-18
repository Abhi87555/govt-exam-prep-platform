package com.jack.sparrow.govt_exam_prep.service;

import com.jack.sparrow.govt_exam_prep.exception.GovtExamPrepException;
import com.jack.sparrow.govt_exam_prep.model.Question;
import com.jack.sparrow.govt_exam_prep.model.SolvedQuestion;
import com.jack.sparrow.govt_exam_prep.model.SolvedQuestionId;
import com.jack.sparrow.govt_exam_prep.repository.QuestionRepository;
import com.jack.sparrow.govt_exam_prep.repository.SolvedQuestionRepository;
import com.jack.sparrow.govt_exam_prep.util.GovtExamPrepUtility;
import com.jack.sparrow.govt_exam_prep.view.RestModel;
import com.jack.sparrow.govt_exam_prep.view.request.AddQuestionRequest;
import com.jack.sparrow.govt_exam_prep.view.request.SubmitQuestionRequest;
import com.jack.sparrow.govt_exam_prep.view.response.GetQuestionResponse;
import com.jack.sparrow.govt_exam_prep.view.response.SubmitQuestionResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.sql.Timestamp;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class QuestionService {

    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private SolvedQuestionRepository solvedQuestionRepository;

    Set<String> categories = Set.of("GENERAL_APTITUDE", "LOGICAL_REASONING", "GENERAL_AWARENESS", "ENGLISH", "MISC");

    Set<String> options = Set.of("optionA", "optionB", "optionC", "optionD");

    @Transactional
    public RestModel addQuestion(AddQuestionRequest addQuestionRequest) {
        validateQuestion(addQuestionRequest);

        byte[] questionImg = null;

        // questionImg is already a Base64 string → store it as bytes
        if (addQuestionRequest.getQuestionImg() != null && !addQuestionRequest.getQuestionImg().isEmpty()) {
            questionImg = Base64.getDecoder().decode(addQuestionRequest.getQuestionImg());
        }

        Question question = new Question(addQuestionRequest.getCategory(), questionImg, addQuestionRequest.getQuestionText(),
                addQuestionRequest.getOptionA(), addQuestionRequest.getOptionB(), addQuestionRequest.getOptionC(),
                addQuestionRequest.getOptionD(), addQuestionRequest.getAnswer());

        questionRepository.save(question);

        return null;
    }

    public List<RestModel> getQuestions() {
        List<Question> questionList = questionRepository.findAll();

        return questionList.stream()
                .map(q -> new GetQuestionResponse(q.getQuestionId(), -1,
                        q.getQuestionImg() != null ? Base64.getEncoder().encodeToString(q.getQuestionImg()) : null,
                        q.getQuestionText(), q.getCategory(), GovtExamPrepUtility.getOptionMap(q)))
                .collect(Collectors.toList());
    }

    public List<RestModel> getQuestionsByCategory(String category) {
        if (!categories.contains(category)) {
            throw new GovtExamPrepException("Invalid category");
        }
        List<Question> questionList = questionRepository.findByCategory(category);

        return questionList.stream()
                .map(q -> new GetQuestionResponse(q.getQuestionId(), -1,
                        q.getQuestionImg() != null ? Base64.getEncoder().encodeToString(q.getQuestionImg()) : null,
                        q.getQuestionText(), q.getCategory(), GovtExamPrepUtility.getOptionMap(q)))
                .collect(Collectors.toList());
    }

    public List<RestModel> getContestQuestion(long contestId, int sequence) {
        List<Question> questionList = questionRepository.getContestQuestion(contestId, sequence);

        return questionList.stream()
                .map(q -> new GetQuestionResponse(q.getQuestionId(), sequence,
                        q.getQuestionImg() != null ? Base64.getEncoder().encodeToString(q.getQuestionImg()) : null,
                        q.getQuestionText(), q.getCategory(), GovtExamPrepUtility.getOptionMap(q)))
                .collect(Collectors.toList());
    }

    @Transactional
    public SubmitQuestionResponse submitQuestion(SubmitQuestionRequest submitQuestionObj) {

        Question question = questionRepository.findById(submitQuestionObj.getQuestionId()).get();

        boolean isCorrect = question.getCorrectOption().equals(submitQuestionObj.getSelectedOption());

        SolvedQuestionId solvedQuestionId = new SolvedQuestionId(submitQuestionObj.getUserId(), submitQuestionObj.getQuestionId());
        SolvedQuestion solvedQuestion = new SolvedQuestion(solvedQuestionId, submitQuestionObj.getContestId(),
                submitQuestionObj.getSelectedOption(),
                isCorrect, Timestamp.from(Instant.now()));

        solvedQuestionRepository.save(solvedQuestion);

        SubmitQuestionResponse response =  new SubmitQuestionResponse(submitQuestionObj.getUserId(),
            submitQuestionObj.getQuestionId(), question.getQuestionText(), submitQuestionObj.getSelectedOption(),
                LocalDateTime.now());
        if (submitQuestionObj.getContestId() != null) {
            response.setContestId(submitQuestionObj.getContestId());
        } else {
            response.setCorrect(isCorrect);
        }

        return response;
    }

    private void validateQuestion(AddQuestionRequest addQuestionRequest){
        if (addQuestionRequest.getQuestionText() == null || addQuestionRequest.getQuestionText().isEmpty()) {
            throw new GovtExamPrepException("Question text cannot be null or empty");
        }

        if (!categories.contains(addQuestionRequest.getCategory())) {
            throw new GovtExamPrepException("Enter a valid category for the provided question");
        }

        if (addQuestionRequest.getOptionA() == null || addQuestionRequest.getOptionA().isEmpty()) {
            throw new GovtExamPrepException("Provide a valid option A");
        }

        if (addQuestionRequest.getOptionB() == null || addQuestionRequest.getOptionB().isEmpty()) {
            throw new GovtExamPrepException("Provide a valid option B");
        }

        if (addQuestionRequest.getOptionC() == null || addQuestionRequest.getOptionC().isEmpty()) {
            throw new GovtExamPrepException("Provide a valid option C");
        }

        if (addQuestionRequest.getOptionD() == null || addQuestionRequest.getOptionD().isEmpty()) {
            throw new GovtExamPrepException("Provide a valid option D");
        }

        if (addQuestionRequest.getAnswer() == null || addQuestionRequest.getAnswer().isEmpty() || !options.contains(addQuestionRequest.getAnswer())) {
            throw new GovtExamPrepException("Enter a valid option from A, B, C, D for the answer");
        }
    }

}
