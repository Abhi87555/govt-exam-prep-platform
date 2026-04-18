package com.jack.sparrow.govt_exam_prep.view.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.jack.sparrow.govt_exam_prep.view.RestModel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class SubmitContestResponse implements RestModel {

    // IO
    @JsonProperty("contestId")
    private long contestId;

    // IO
    @JsonProperty("userId")
    private long userId;

    // O
    @JsonProperty("questionList")
    private List<SubmitQuestionResponse> questionList;

    // O
    @JsonProperty("totalCorrect")
    private int totalCorrect;

    // O
    @JsonProperty("totalIncorrect")
    private int totalIncorrect;

    // O
    @JsonProperty("score")
    private double score;

    // O
    @JsonProperty("timeTaken")
    private long timeTaken;
}
