package com.jack.sparrow.govt_exam_prep.web;

import com.jack.sparrow.govt_exam_prep.response.ResponseBody;
import com.jack.sparrow.govt_exam_prep.service.GovtExamPrepService;
import com.jack.sparrow.govt_exam_prep.view.request.AddQuestionRequest;
import com.jack.sparrow.govt_exam_prep.view.request.CreateContestRequest;
import com.jack.sparrow.govt_exam_prep.view.request.RegisterUserRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/gep/admin/")
public class GovtExamPrepAdminController {

    @Autowired
    private GovtExamPrepService service;

    @PostMapping(value="/register", produces = "application/json",
            consumes = "application/json")
    public ResponseEntity<ResponseBody> register(RequestEntity<RegisterUserRequest> request) {
        request.getBody().setRole("ADMIN");
        return service.register(request);
    }

    @PostMapping(value = "/contest", produces = "application/json",
            consumes = "application/json")
    public ResponseEntity<ResponseBody> createContest(RequestEntity<CreateContestRequest> request) {
        return service.createContest(request);
    }

    @PostMapping(value = "/question/add", produces = "application/json",
            consumes = "application/json")
    public ResponseEntity<ResponseBody> addQuestion(RequestEntity<AddQuestionRequest> request) {
        return service.addQuestion(request);
    }
}
