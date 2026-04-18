package com.jack.sparrow.govt_exam_prep.view.request;

import com.fasterxml.jackson.annotation.JsonProperty;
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
public class CreateContestRequest {

    @JsonProperty("contestName")
    private String contestName;

    @DateTimeFormat(pattern = "dd-MM-yyyy'T'HH:mm:ss")
    @JsonProperty("startDate")
    private LocalDateTime startDate;

    @DateTimeFormat(pattern = "dd-MM-yyyy'T'HH:mm:ss")
    @JsonProperty("endDate")
    private LocalDateTime endDate;

    @JsonProperty("duration")
    private int duration;
}
