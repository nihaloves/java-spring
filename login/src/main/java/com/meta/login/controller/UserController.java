package com.meta.login;

import com.meta.login.service.UserService;
import com.meta.login.service.UserService.UserServiceResult;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/")
    public String showLoginPage() {
        return "index";
    }

    @PostMapping("/loginUser")
    public String loginUser(
            @RequestParam String username,
            @RequestParam String password) {

        UserServiceResult result =
                userService.loginUser(username, password);

        if (result == UserServiceResult.LOGIN_SUCCESS) {
            return "success";
        }

        return "index";
    }
}
