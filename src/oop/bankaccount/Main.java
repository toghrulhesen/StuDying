package oop.bankaccount;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount(null, "123456");

        acc.withdraw(new BigDecimal(12));

        acc.deposit(new BigDecimal(123134));

        acc.withdraw(new BigDecimal(5));




        System.out.println(acc.showInfo());
    }
}
