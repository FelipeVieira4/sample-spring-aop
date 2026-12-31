package com.course.demoAspect.service;

import org.springframework.stereotype.Service;

@Service
public class MembershipService {
    
    public void addAccount() {
        System.out.println(getClass() + ": <MEMBERSHIP> DOING MY DB WORK: ADDING AN ACCOUNT");
    }
}
