import java.util.Scanner;

class Notification {

    void sendNotification() {
        System.out.println("Sending Notification...");
    }
}

class EmailNotification extends Notification {

    @Override
    void sendNotification() {
        System.out.println("Email Notification Sent Successfully!");
        System.out.println("Message: Your account has been updated.");
    }
}

class SMSNotification extends Notification {

    @Override
    void sendNotification() {
        System.out.println("SMS Notification Sent Successfully!");
        System.out.println("Message: Your OTP is 123456.");
    }
}

class PushNotification extends Notification {

    @Override
    void sendNotification() {
        System.out.println("Push Notification Sent Successfully!");
        System.out.println("Message: You have a new offer!");
    }
}

public class NotificationManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("NOTIFICATION MANAGEMENT");

        System.out.println("\n1. Email Notification");
        System.out.println("2. SMS Notification");
        System.out.println("3. Push Notification");

        System.out.print("Choose Notification Type: ");
        int choice = sc.nextInt();

        Notification notification = null;

        if (choice == 1) {
            notification = new EmailNotification();

        } else if (choice == 2) {
            notification = new SMSNotification();

        } else if (choice == 3) {
            notification = new PushNotification();

        } else {
            System.out.println("Invalid Notification Type!");
            sc.close();
            return;
        }

        notification.sendNotification();

        sc.close();
    }
}