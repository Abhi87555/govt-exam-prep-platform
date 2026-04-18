package com.jack.sparrow.govt_exam_prep.view.request;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class SubmitQuestionRequest {

    // IO
    @JsonProperty("questionId")
    private long questionId;

    @JsonProperty("contestId")
    private Long contestId;

    @JsonIgnore
    private long userId;

    // IO
    @JsonProperty("selectedOption")
    private String selectedOption;
}
