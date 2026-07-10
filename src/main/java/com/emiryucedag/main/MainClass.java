package com.emiryucedag.main;

import com.emiryucedag.config.AppConfig;
import com.emiryucedag.model.User;
import com.emiryucedag.services.LoginService;
import com.emiryucedag.services.UserService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.ArrayList;
import java.util.List;

public class MainClass {
    public static void main(String[] args) {

        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        UserService userService = context.getBean(UserService.class);

        for(User user : userService.getUserList()) {
            System.out.println(user);
        }

        LoginService loginService = new LoginService();
        loginService.login();
    }
}
