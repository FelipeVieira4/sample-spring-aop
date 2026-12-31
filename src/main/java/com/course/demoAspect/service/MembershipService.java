package com.course.demoAspect.service;

import org.springframework.stereotype.Service;

@Service
public class MembershipService {
    
    public void addAccount() {
        System.out.println(getClass() + ": <MEMBERSHIP> DOING MY DB WORK: ADDING AN ACCOUNT");
    }

    public void addOtherThings() {
        System.out.println(getClass() + ": <MEMBERSHIP> add other things");
    }
}
