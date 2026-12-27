package oop.bankaccount;

import java.math.BigDecimal;

public class BankAccount {

    //Constructor ad və hesab nömrəsini qəbul etsin, ilkin balans isə 0 olsun.+
    //Ad boş ola bilməz. -
    // Getter və setter ilə yoxlayın.+
    //Hesab nömrəsi yalnız oxuna bilsin, sonradan dəyişdirilməsin.+
    //Balans kənardan birbaşa dəyişdirilə bilməsin, yalnız oxunsun.+
    //deposit(amount) metodu balansı artırsın. Məbləğ 0 və ya mənfi olarsa, xəta mesajı çıxsın.+
    //withdraw(amount) metodu balansdan pul çıxarsın. Məbləğ müsbət olmalı və balansdan çox olmamalıdır.+
    //showInfo() metodu hesab haqqında məlumatı ekrana çıxarsın.+


    private String ownerName;
    private final String accountNumber;
    private BigDecimal balance = new BigDecimal(0);


    public BankAccount(String ownerName, String accountNumber) {
        setOwnerName(ownerName);
        this.accountNumber = accountNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        if (ownerName.isBlank())
            throw new IllegalArgumentException("Ad boş ola bilmez");

        this.ownerName = ownerName;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public BigDecimal getBalance() {
        return balance;
    }
    //burada anotasiya dusur ona gore null validasiyasi qoymadim
    public void deposit(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) > 0) {
            balance = balance.add(amount);
            System.out.println("\nBalans ugurla artirildi");
        } else {
            System.out.println("\nXeta mesaji");
        }
    }

    //burada da @NotNull anotasiyasi avtomatik gelir ona gore elave yoxlamadim
    public void withdraw(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("Keçərli bir eded daxil edin");
            return;
        } else if (balance.compareTo(amount) < 0) {
            System.out.println("\nBalansda kifayet qeder mebleg yoxdur");
            return;
        }
        balance = balance.subtract(amount);
        System.out.println("Kartınızı və pulunuzu götürün");
    }

    public String showInfo() {
        return "\nBankAccount:" +
                "\n\tOwner Name= " + ownerName +
                "\n\tAccount Number= " + accountNumber +
                "\n\tBalance= " + balance + " AZN";
    }

}
