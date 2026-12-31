
package com.course.demoAspect;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.course.demoAspect.service.AccountService;

@SpringBootApplication
public class DemoAspectApplication implements CommandLineRunner {
    private final AccountService accountService;

    public DemoAspectApplication(AccountService accountService) {
        this.accountService = accountService;
    }

    public static void main(String[] args) {
        SpringApplication.run(DemoAspectApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        this.accountService.addAccount();
    }
}
