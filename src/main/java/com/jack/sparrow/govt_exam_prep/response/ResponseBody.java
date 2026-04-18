package com.jack.sparrow.govt_exam_prep.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.jack.sparrow.govt_exam_prep.view.RestModel;
import com.jack.sparrow.govt_exam_prep.exception.GovtExamPrepError;

import java.io.Serializable;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ResponseBody implements Serializable {

    @JsonProperty("status")
    private String status;

    @JsonProperty("results")
    private List<RestModel> results;

    @JsonProperty("error")
    private GovtExamPrepError govtExamPrepError;

    public ResponseBody(String status, List<RestModel> results) {
        this.status = status;
        this.results = results;
    }

    public ResponseBody(String status, GovtExamPrepError govtExamPrepError) {
        this.status = status;
        this.govtExamPrepError = govtExamPrepError;
    }

    public ResponseBody(String status, List<RestModel> results, GovtExamPrepError govtExamPrepError) {
        this.status = status;
        this.results = results;
        this.govtExamPrepError = govtExamPrepError;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<RestModel> getResults() {
        return results;
    }

    public void setResults(List<RestModel> results) {
        this.results = results;
    }

    public GovtExamPrepError getError() {
        return govtExamPrepError;
    }

    public void setError(GovtExamPrepError govtExamPrepError) {
        this.govtExamPrepError = govtExamPrepError;
    }
}

