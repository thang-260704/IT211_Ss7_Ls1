package com.example.it211_ss7_ls1;

import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    public boolean processPayment(String accountNumber, double amount) {

        System.out.println("SERVICE: Đang xử lý thanh toán cho tài khoản " + accountNumber);

        try {
            Thread.sleep(150);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        return true;
    }
}