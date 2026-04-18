package com.jack.sparrow.govt_exam_prep.view.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.jack.sparrow.govt_exam_prep.view.RestModel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Map;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class GetQuestionResponse implements RestModel {

    @JsonProperty("questionId")
    private long questionId;

    @JsonProperty("questionSeq")
    private int questionSeq;

    @JsonProperty("questionText")
    private String questionText;

    @JsonProperty("questionImg")
    private String questionImg;

    @JsonProperty("category")
    private String category;

    @JsonProperty("options")
    private Map<String, String> options;
}
