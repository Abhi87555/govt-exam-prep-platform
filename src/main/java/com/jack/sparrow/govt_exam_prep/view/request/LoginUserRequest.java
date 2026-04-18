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
public class LoginUserRequest {

    @JsonProperty("username")
    private String username;

    @JsonProperty(value = "password")
    private String password;
}
