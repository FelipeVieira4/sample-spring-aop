package com.course.demoAspect.service;

import org.springframework.stereotype.Service;

@Service
public class MembershipService {
    
    public void addAccount() {
        System.out.println(getClass() + ": <MEMBERSHIP> DOING MY DB WORK: ADDING AN ACCOUNT");
    }

    public int addOtherThings(int age, String name) {
        System.out.println(getClass() + ": <MEMBERSHIP> add other things");

        System.out.println("Age : ["+age+"] and Name : ["+name+"]");

        return 1;
    }
}
