
package com.course.demoAspect;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.course.demoAspect.service.AccountService;
import com.course.demoAspect.service.MembershipService;
import com.course.demoAspect.service.UserService;

@SpringBootApplication
public class DemoAspectApplication implements CommandLineRunner {
    private final AccountService accountService;
    private final MembershipService membershipService;
    private final UserService userService;

    public DemoAspectApplication(AccountService accountService,
                                MembershipService membershipService,
                                UserService userService
    ) {
        this.accountService = accountService;
        this.membershipService = membershipService;
        this.userService = userService;
    }

    public static void main(String[] args) {
        SpringApplication.run(DemoAspectApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        //accountService.addAccount();
        //accountService.addAccount2(25);
        //membershipService.addAccount();
        membershipService.addOtherThings(25,"Roberto");

        
        //userService.createUser();
        //userService.getAnyInfoAboutUser();
        //userService.setAnyInfoAboutUser("ABCD");
    }
}
