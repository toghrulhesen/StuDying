package oop.notificationTask;

public class EmailNotification extends Notification{

    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public void send() throws InterruptedException {
        System.out.print("E-mail gonderilir");
        for (int i = 0; i < 3; i++) {
            Thread.sleep(1000);
            System.out.print(".");
        }

        Thread.sleep(500);
        System.out.println(message + "\nE-mail gonderildi");
    }
}
