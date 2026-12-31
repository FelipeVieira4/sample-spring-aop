package com.course.demoAspect.service;

import org.springframework.stereotype.Service;

@Service
public class AccountService {
    
    public void addAccount() {
        System.out.println(getClass() + ": DOING MY DB WORK: ADDING AN ACCOUNT");
    }
}
