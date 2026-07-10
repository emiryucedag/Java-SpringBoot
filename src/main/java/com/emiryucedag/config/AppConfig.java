package com.emiryucedag.config;

import com.emiryucedag.model.User;
import com.emiryucedag.services.UserService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;

@Configuration
public class AppConfig {

    @Bean
    public UserService userService(){
        UserService userService = new UserService();

        List<User> userList = new ArrayList<>();
        userList.add(new User("Emir"));
        userList.add(new User("Bruno"));

        userService.setUserList(userList);
        return userService;
    }
}
