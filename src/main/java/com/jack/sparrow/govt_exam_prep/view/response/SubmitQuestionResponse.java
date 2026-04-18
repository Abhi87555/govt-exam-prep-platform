package com.jack.sparrow.govt_exam_prep.view.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.jack.sparrow.govt_exam_prep.view.RestModel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class SubmitQuestionResponse implements RestModel {

    // IO
    @JsonProperty("userId")
    private long userId;

    // IO
    @JsonProperty("questionId")
    private long questionId;

    @JsonProperty("contestId")
    private Long contestId;

    // O
    @JsonProperty("questionText")
    private String questionText;

    // IO
    @JsonProperty("selectedOption")
    private String selectedOption;

    // O - if contestId is not null then do not set isCorrect
    @JsonProperty("isCorrect")
    private boolean isCorrect;

    // O
    @DateTimeFormat(pattern = "dd-MM-yyyy HH:mm:ss")
    @JsonProperty("submittedDate")
    private LocalDateTime submittedDate;

    public SubmitQuestionResponse(long userId, long questionId, String questionText, String selectedOption, LocalDateTime submittedDate) {
        this.userId = userId;
        this.questionId = questionId;
        this.questionText = questionText;
        this.selectedOption = selectedOption;
        this.submittedDate = submittedDate;
    }
}
