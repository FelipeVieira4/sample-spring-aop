
package com.course.demoAspect;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.course.demoAspect.service.AccountService;
import com.course.demoAspect.service.MembershipService;

@SpringBootApplication
public class DemoAspectApplication implements CommandLineRunner {
    private final AccountService accountService;
    private final MembershipService membershipService;

    public DemoAspectApplication(AccountService accountService,
                                MembershipService membershipService
    ) {
        this.accountService = accountService;
        this.membershipService = membershipService;
    }

    public static void main(String[] args) {
        SpringApplication.run(DemoAspectApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        accountService.addAccount();
        accountService.addAccount2(25);
        membershipService.addAccount();
        membershipService.addOtherThings();
    }
}
