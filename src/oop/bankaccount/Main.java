package oop.bankaccount;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount("dafewfwe", "123456");

        acc.deposit(new BigDecimal(0));

        acc.withdraw(new BigDecimal(8));




        System.out.println(acc.showInfo());
    }
}
