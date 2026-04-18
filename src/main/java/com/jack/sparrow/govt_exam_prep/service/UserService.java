package com.jack.sparrow.govt_exam_prep.service;

import com.jack.sparrow.govt_exam_prep.exception.GovtExamPrepException;
import com.jack.sparrow.govt_exam_prep.model.User;
import com.jack.sparrow.govt_exam_prep.repository.UserRepository;
import com.jack.sparrow.govt_exam_prep.view.RestModel;
import com.jack.sparrow.govt_exam_prep.view.request.LoginUserRequest;
import com.jack.sparrow.govt_exam_prep.view.request.RegisterUserRequest;
import com.jack.sparrow.govt_exam_prep.view.response.GetUserResponse;
import com.jack.sparrow.govt_exam_prep.view.response.LoginUserResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JWTService jwtService;

    @Autowired
    AuthenticationManager authManager;

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

    public RestModel register(RegisterUserRequest userRequest) {
        validateUser(userRequest);
        User user = new User(userRequest.getUsername(), userRequest.getEmail(), userRequest.getMobile());
        user.setPassword(encoder.encode(userRequest.getPassword()));
        user.setRole(userRequest.getRole());
        userRepository.save(user);
        return null;
    }

    public LoginUserResponse login(LoginUserRequest loginRequest) {
        Authentication authentication =
                authManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequest.getUsername(),
                        loginRequest.getPassword()));
        if (!authentication.isAuthenticated()) {
            throw new BadCredentialsException("Invalid username or password");
        }
        String token = jwtService.generateToken(loginRequest.getUsername());

        User user = userRepository.findByUsername(loginRequest.getUsername());

        return new LoginUserResponse(user.getUserId(), user.getUsername(), user.getEmail(), user.getMobile(),
                user.getRole(), token);
    }

    public GetUserResponse getUser(String authHeader) {
        String token = authHeader.substring(7);

        String username = jwtService.extractUserName(token);

        User user = userRepository.findByUsername(username);

        if (user == null) {
            throw new GovtExamPrepException("Session expired, please login again");
        }

        return new GetUserResponse(user.getUserId(), user.getUsername(), user.getEmail(), user.getMobile(), user.getRole());
    }

    private void validateUser(RegisterUserRequest userRequest) {

        if (userRepository.findByUsername(userRequest.getUsername()) != null) {
            throw new GovtExamPrepException("User name already exist, choose a different user name");
        }

        if (userRequest.getEmail().matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\\\.[a-zA-Z]{2,6}$")) {
            throw new GovtExamPrepException("Enter a valid email");
        }

        if (userRequest.getMobile().length() != 10) {
            throw new GovtExamPrepException("Enter a valid mobile number");
        }

        if (userRequest.getPassword().length() <= 6 || userRequest.getPassword().length() > 14) {
            throw new GovtExamPrepException("Enter a password which length is greater than 6 and less than 14");
        }

    }
}
