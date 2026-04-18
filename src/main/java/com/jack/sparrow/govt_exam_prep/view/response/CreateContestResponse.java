package com.jack.sparrow.govt_exam_prep.view.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.jack.sparrow.govt_exam_prep.view.RestModel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class CreateContestResponse implements RestModel {

    @JsonProperty("contestId")
    private long contestId;

    @JsonProperty("contestName")
    private String contestName;
}
