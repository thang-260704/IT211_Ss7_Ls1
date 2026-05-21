package com.example.it211_ss7_ls1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class It211Ss7Ls1Application
        implements CommandLineRunner {

    @Autowired
    private TransactionService transactionService;

    public static void main(String[] args) {
        SpringApplication.run(
                It211Ss7Ls1Application.class,
                args);
    }

    @Override
    public void run(String... args) {

        transactionService.processPayment(
                "123456789",
                1000);
    }
}