package com.jack.sparrow.govt_exam_prep.web;

import com.jack.sparrow.govt_exam_prep.response.ResponseBody;
import com.jack.sparrow.govt_exam_prep.service.GovtExamPrepService;
import com.jack.sparrow.govt_exam_prep.view.request.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/govt-exam-prep/")
public class GovtExamPrepController {

    @Autowired
    private GovtExamPrepService service;

    @PostMapping(value="/register", produces = "application/json",
            consumes = "application/json")
    public ResponseEntity<ResponseBody> register(RequestEntity<RegisterUserRequest> request) {
        RegisterUserRequest registerUser = request.getBody();
        registerUser.setRole("USER");
        return service.register(request);
    }

    @PostMapping(value="/login", produces = "application/json",
            consumes = "application/json")
    public ResponseEntity<ResponseBody> login(RequestEntity<LoginUserRequest> request) {
        return service.login(request);
    }

    @GetMapping(value="/userInfo", produces = "application/json")
    public ResponseEntity<ResponseBody> getUser(@RequestHeader(value = "Authorization", required = false) String authHeader) {
        return service.getUser(authHeader);
    }

    @GetMapping(value = "/contest", produces = "application/json")
    public ResponseEntity<ResponseBody> getContest(@RequestHeader(value = "Authorization", required = false) String authHeader) {
        return service.getContest(authHeader);
    }

    @PostMapping(value = "/contest/start", produces = "application/json",
            consumes = "application/json")
    public ResponseEntity<ResponseBody> attemptContest(RequestEntity<AttemptContestRequest> request) {
        return service.attemptContest(request);
    }

    @GetMapping(value = "/contest/{contestId}", produces = "application/json")
    public ResponseEntity<ResponseBody> isContestAttempted(
            @RequestHeader(value = "Authorization", required = false) String authHeader,
            @PathVariable long contestId) {
        return service.isContestAttempted(contestId, authHeader);
    }

    @PostMapping(value = "/contest", produces = "application/json",
            consumes = "application/json")
    public ResponseEntity<ResponseBody> submitContest(RequestEntity<SubmitContestRequest> request) {
        return service.submitContest(request);
    }

    @GetMapping(value = "/questions/all", produces = "application/json")
    public ResponseEntity<ResponseBody> getQuestions(@RequestHeader(value = "Authorization", required = false) String authHeader){
        return service.getQuestions(authHeader);
    }

    @GetMapping(value = "/questions", produces = "application/json")
    public ResponseEntity<ResponseBody> getQuestionsByCategory(
            @RequestHeader(value = "Authorization", required = false) String authHeader,
            @RequestParam String category) {
        return service.getQuestionsByCategory(category, authHeader);
    }

    @GetMapping(value = "/contests/{contestId}/questions/{sequence}", produces = "application/json")
    public ResponseEntity<ResponseBody> getContestQuestion(
            @RequestHeader(value = "Authorization", required = false) String authHeader,
            @PathVariable long contestId,
            @PathVariable int sequence) {
        return service.getContestQuestion(authHeader, contestId, sequence);
    }

    @PostMapping(value = "/questions", produces = "application/json",
            consumes = "application/json")
    public ResponseEntity<ResponseBody> submitQuestion(RequestEntity<SubmitQuestionRequest> request) {
        return service.submitQuestion(request);
    }

    @GetMapping(value = "/leaderboard", produces = "application/json")
    public ResponseEntity<ResponseBody> getLeaderBoard(@RequestHeader(value = "Authorization", required = false) String authHeader){
        return service.getLeaderBoard(authHeader);
    }

    @GetMapping(value = "/leaderboard/paginated", produces = "application/json")
    public ResponseEntity<ResponseBody> getLeaderBoardPaginated(
            @RequestHeader(value = "Authorization", required = false) String authHeader,
            @RequestParam int page,
            @RequestParam int size){
        return service.getLeaderBoardPaginated(page, size, authHeader);
    }

    @GetMapping(value = "/leaderboard/rank", produces = "application/json")
    public ResponseEntity<ResponseBody> getYourRank(@RequestHeader(value = "Authorization", required = false) String authHeader){
        return service.getYourRank(authHeader);
    }
}