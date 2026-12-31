package com.course.demoAspect.service;

import org.springframework.stereotype.Service;

@Service
public class AccountService {
    
    public void addAccount() {
        System.out.println(getClass() + ": DOING MY DB WORK: ADDING AN ACCOUNT");
        addAccount2(25); // chamadas proprias nao rodam o @Aspect
    }

    public boolean addAccount2(int numA) {
        System.out.println(getClass() + ": NUMBER ("+numA+")!");
        return true;
    }
}
