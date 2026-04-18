package com.jack.sparrow.govt_exam_prep.view.request;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class AttemptContestRequest {

    @JsonIgnore
    private long userId;

    @JsonProperty("contestId")
    private long contestId;

    @JsonProperty("startedAt")
    private LocalDateTime startedAt;
}
