package oop.notificationTask;

public class Notification {
    public String recipient;
    public String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public void send() throws InterruptedException {
        System.out.print("Mesaj gonderilir");
        for (int i = 0; i < 3; i++) {
            Thread.sleep(1000);
            System.out.print(".");
        }

        Thread.sleep(500);
        System.out.println(message+"\nMesaj gonderildi");
    }
}
