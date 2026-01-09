package com.spring.springaop.restAPI;

import com.spring.springaop.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
public class API {

    @Autowired
    private UserService userService;

    @GetMapping("/")
    public String userLogin(){
        userService.login();
        return "User logged in successfully.";
    }
}
