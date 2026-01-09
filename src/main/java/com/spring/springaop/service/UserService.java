package com.spring.springaop.service;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Getter
    @Setter
    @AllArgsConstructor
    public class User{
        private String name;
        private int age;
        private String address;
    }

    public User user;

    public UserService(){
        this.user = new User("John Doe", 30, "123 Main St");
    }

    public void login() {
        System.out.println("User logged in successfully.");
    }

    public void logout() throws Exception {
        System.out.println("User logged out successfully.");
        throw new Exception("Logout failed due to some error.");
    }
}
