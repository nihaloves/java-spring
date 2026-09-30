package com.meta.login.service;

import org.springframework.stereotype.Service;

import com.meta.login.User;
import com.meta.login.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public enum UserServiceResult {
        LOGIN_SUCCESS,
        LOGIN_FAIL
    }

    public UserServiceResult loginUser(String username, String password) {

        User user = userRepository.findUserByUserName(username);

        if (user != null && user.getPassword().equals(password)) {
            return UserServiceResult.LOGIN_SUCCESS;
        }

        return UserServiceResult.LOGIN_FAIL;
    }
}
