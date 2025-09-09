package com.nimblix.prointern.service;

import com.nimblix.prointern.dto.SignupRequest;
import com.nimblix.prointern.model.User;

public interface UserService {

    User registerUser(SignupRequest register);

    User loginUser(String email, String password);
}
