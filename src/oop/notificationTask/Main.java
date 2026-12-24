package oop.notificationTask;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        Scanner sc = new Scanner(System.in);

        System.out.println("SMS-i kime gonderirsen ?\n");
        String recipient = sc.nextLine();
        System.out.println("\nMesajin nedir ?\n");
        String msg = sc.nextLine();


        Notification smsObj = new SMSNotification(recipient, msg);
        smsObj.send();


        System.out.println("\n\nE-mail-i kime gonderirsen ?\n");
         recipient = sc.nextLine();
        System.out.println("\nMesajin nedir ?\n");
         msg = sc.nextLine();
         Notification emailobj = new EmailNotification(recipient,msg);
         emailobj.send();
    }
}
