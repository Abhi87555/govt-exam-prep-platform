package com.jack.sparrow.govt_exam_prep.view.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class AddQuestionRequest {

    @JsonProperty("questionText")
    private String questionText;

    @JsonProperty("questionImg")
    private String questionImg;

    @JsonProperty("category")
    private String category;

    @JsonProperty("optionA")
    private String optionA;

    @JsonProperty("optionB")
    private String optionB;

    @JsonProperty("optionC")
    private String optionC;

    @JsonProperty("optionD")
    private String optionD;

    @JsonProperty("answer")
    private String answer;
}
