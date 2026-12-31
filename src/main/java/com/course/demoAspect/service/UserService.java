package com.course.demoAspect.service;

import org.springframework.stereotype.Service;

@Service
public class UserService { 
    public void createUser() {
        System.out.println(getClass() + ": <USER> CREATING AN USER");
    }

    public void getAnyInfoAboutUser() {
        System.out.println(getClass() + ": <USER> GETTING INFOS ABOUT USER");
    }

    public void setAnyInfoAboutUser(String info) {
        System.out.println(getClass() + ": <USER> SETTING INFOS ABOUT USER ["+info+"]");
    }
}
