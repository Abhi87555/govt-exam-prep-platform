package com.jack.sparrow.govt_exam_prep.service;

import com.jack.sparrow.govt_exam_prep.exception.GovtExamPrepError;
import com.jack.sparrow.govt_exam_prep.exception.GovtExamPrepException;
import com.jack.sparrow.govt_exam_prep.model.User;
import com.jack.sparrow.govt_exam_prep.repository.UserRepository;
import com.jack.sparrow.govt_exam_prep.response.ResponseBody;
import com.jack.sparrow.govt_exam_prep.view.RestModel;
import com.jack.sparrow.govt_exam_prep.view.request.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class GovtExamPrepService {

    @Autowired
    private ContestService contestService;

    @Autowired
    private QuestionService questionService;

    @Autowired
    private LeaderboardService leaderboardService;

    @Autowired
    private UserService userService;

    @Autowired
    private JWTService jwtService;

    @Autowired
    private UserRepository userRepository;


    // ------------------------ AUTH ------------------------

    public ResponseEntity<ResponseBody> register(RequestEntity<RegisterUserRequest> request) {
        try {
            RegisterUserRequest body = request.getBody();
            return createResponse(userService.register(body));
        } catch (Exception e){
            return createResponse(e);
        }
    }

    public ResponseEntity<ResponseBody> login(RequestEntity<LoginUserRequest> request) {
        try {
            LoginUserRequest body = request.getBody();
            return createResponse(userService.login(body));
        } catch (BadCredentialsException e) {
            throw e;
        } catch (Exception e){
            return createResponse(e);
        }
    }

    public ResponseEntity<ResponseBody> getUser(String authHeader) {
        try {
            return createResponse(userService.getUser(authHeader));
        } catch (BadCredentialsException e) {
            throw e;
        } catch (Exception e){
            return createResponse(e);
        }
    }

    private void validateUserAction(String authHeader, String username) {
        String token = authHeader.substring(7);

        String userFromToken = jwtService.extractUserName(token);

        if (!userFromToken.equals(username)) {
            throw new BadCredentialsException("Unauthorized action");
        }
    }

    private void validateUserAction(String authHeader, long userId) {
        String token = authHeader.substring(7);

        String username = jwtService.extractUserName(token);

        User user = userRepository.findByUsername(username);
        if (user.getUserId() != userId) {
            throw new BadCredentialsException("Unauthorized action");
        }
    }

    private long getUserId(String authHeader) {
        String token = authHeader.substring(7);

        String username = jwtService.extractUserName(token);

        User user = userRepository.findByUsername(username);
        return user.getUserId();
    }


    // ------------------------ CONTEST ------------------------

    public ResponseEntity<ResponseBody> createContest(RequestEntity<CreateContestRequest> request){
        try {
            CreateContestRequest body = request.getBody();
            return createResponse(contestService.createContest(body));
        } catch (Exception e){
            return createResponse(e);
        }
    }

    public ResponseEntity<ResponseBody> getContest(String authHeader){
        try {
            return createResponse(contestService.getContest());
        } catch (Exception e){
            return createResponse(e);
        }
    }

    public ResponseEntity<ResponseBody> attemptContest(RequestEntity<AttemptContestRequest> request){
        try {
            AttemptContestRequest body = request.getBody();
            long userId = getUserId(request.getHeaders().getFirst("Authorization"));
            body.setUserId(userId);
            return createResponse(contestService.attemptContest(body));
        } catch (Exception e){
            return createResponse(e);
        }
    }

    public ResponseEntity<ResponseBody> isContestAttempted(long contestId, String authHeader){
        try {
            long userId = getUserId(authHeader);
            return createResponse(contestService.isContestAttempted(userId, contestId));
        } catch (Exception e){
            return createResponse(e);
        }
    }

    public ResponseEntity<ResponseBody> submitContest(RequestEntity<SubmitContestRequest> request){
        try {
            SubmitContestRequest body = request.getBody();
            long userId = getUserId(request.getHeaders().getFirst("Authorization"));
            body.setUserId(userId);
            body.setSubmissionTime(LocalDateTime.now());
            return createResponse(contestService.submitContest(body));
        } catch (Exception e){
            return createResponse(e);
        }
    }


    // ------------------------ QUESTIONS ------------------------

    public ResponseEntity<ResponseBody> getQuestions(String authHeader){
        try {
            return createResponse(questionService.getQuestions());
        } catch (Exception e){
            return createResponse(e);
        }
    }

    public ResponseEntity<ResponseBody> getQuestionsByCategory(String authHeader, String category) {
        try {
            return createResponse(questionService.getQuestionsByCategory(category));
        } catch (Exception e){
            return createResponse(e);
        }
    }

    public ResponseEntity<ResponseBody> getContestQuestion(String authHeader, long contestId, int sequence) {
        try {
            return createResponse(questionService.getContestQuestion(contestId, sequence));
        } catch (Exception e){
            return createResponse(e);
        }
    }

    public ResponseEntity<ResponseBody> submitQuestion(RequestEntity<SubmitQuestionRequest> request) {
        try {
            SubmitQuestionRequest body = request.getBody();
            long userId = getUserId(request.getHeaders().getFirst("Authorization"));
            body.setUserId(userId);
            return createResponse(questionService.submitQuestion(body));
        } catch (Exception e){
            return createResponse(e);
        }
    }

    public ResponseEntity<ResponseBody> addQuestion(RequestEntity<AddQuestionRequest> request) {
        try {
            AddQuestionRequest body = request.getBody();
            return createResponse(questionService.addQuestion(body));
        } catch (Exception e){
            return createResponse(e);
        }
    }


    // ------------------------ LEADERBOARD ------------------------

    public ResponseEntity<ResponseBody> getLeaderBoard(String authHeader){
        try {
            return createResponse(leaderboardService.getLeaderBoard());
        } catch (Exception e){
            return createResponse(e);
        }
    }

    public ResponseEntity<ResponseBody> getLeaderBoardPaginated(int page, int size, String authHeader){
        try {
            return createResponse(leaderboardService.getLeaderBoardPaginated(page, size));
        } catch (Exception e){
            return createResponse(e);
        }
    }

    public ResponseEntity<ResponseBody> getYourRank(String authHeader){
        try {
            long userId = getUserId(authHeader);
            return createResponse(leaderboardService.getYourRank(userId));
        } catch (Exception e){
            return createResponse(e);
        }
    }


    // ------------------------ RESPONSE HELPERS ------------------------

    private ResponseEntity<ResponseBody> createResponse(RestModel restModel) {
        List<RestModel> restModelList = new ArrayList<>();
        if (restModel != null) restModelList.add(restModel);
        ResponseBody responseBody = new ResponseBody("success", restModelList);
        return new ResponseEntity<>(responseBody, HttpStatus.OK);
    }

    private ResponseEntity<ResponseBody> createResponse(List<RestModel> restModelList) {
        ResponseBody responseBody = new ResponseBody("success", restModelList);
        return new ResponseEntity<>(responseBody, HttpStatus.OK);
    }

    private ResponseEntity<ResponseBody> createResponse(Exception e) {
        GovtExamPrepError govtExamPrepError =
                e instanceof GovtExamPrepException ? ((GovtExamPrepException) e).getError()
                        : new GovtExamPrepError(e.getMessage());
        ResponseBody responseBody = new ResponseBody("failure", govtExamPrepError);
        return new ResponseEntity<>(responseBody, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
