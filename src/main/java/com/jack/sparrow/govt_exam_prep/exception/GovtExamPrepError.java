package com.jack.sparrow.govt_exam_prep.exception;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@JsonInclude(JsonInclude.Include.NON_NULL)
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class GovtExamPrepError {

    @JsonProperty("errorMessage")
    private String errorMessage;

    @JsonProperty("causedBy")
    private GovtExamPrepError causedBy;

    public GovtExamPrepError(String errorMessage) {
        this.errorMessage = errorMessage;
    }
}