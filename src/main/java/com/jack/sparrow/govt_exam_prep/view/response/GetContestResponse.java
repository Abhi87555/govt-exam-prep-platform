package com.jack.sparrow.govt_exam_prep.view.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.jack.sparrow.govt_exam_prep.view.RestModel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class GetContestResponse implements RestModel {

    @JsonProperty("contestId")
    private long contestId;

    @JsonProperty("contestName")
    private String contestName;

    @DateTimeFormat(pattern = "dd/MM/yyyy")
    @JsonProperty("contestStartDate")
    private Date contestStartDate;

    @JsonProperty("contestEndDate")
    private Date contestEndDate;

    @JsonProperty("contestDuration")
    private int duration;
}
