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
public class LoginUserResponse implements RestModel {

    @JsonProperty("userId")
    private Long userId;

    @JsonProperty("username")
    private String username;

    @JsonProperty("email")
    private String email;

    @JsonProperty("mobile")
    private String mobile;

    @JsonProperty("role")
    private String role;

    @JsonProperty("token")
    private String token;
}
