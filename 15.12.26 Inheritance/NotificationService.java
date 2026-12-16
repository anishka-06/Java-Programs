
class Notification {
    String recipient;
    String message;

    Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    // Copy constructor
    Notification(Notification n) {
        this.recipient = n.recipient;
        this.message = n.message;
    }

    void send() {
        System.out.println("Recipient: " + recipient);
        System.out.println("Message: " + message);
    }
}

class EmailNotification extends Notification {
    String subject;
    boolean attachment;

    EmailNotification(String recipient, String message,
                      String subject, boolean attachment) {

        super(recipient, message);
        this.subject = subject;
        this.attachment = attachment;
    }

    // Copy constructor
    EmailNotification(EmailNotification e) {
        super(e);
        this.subject = e.subject;
        this.attachment = e.attachment;
    }

    void send() {
        System.out.println("\nEMAIL NOTIFICATION");
        super.send();
        System.out.println("Subject: " + subject);
        System.out.println("Attachment: " + attachment);
    }
}

class SMSNotification extends Notification {
    String phoneNumber;
    int characterLimit;

    SMSNotification(Notification n, String phoneNumber,
                    int characterLimit) {

        super(n);
        this.phoneNumber = phoneNumber;
        this.characterLimit = characterLimit;
    }

    // Copy constructor
    SMSNotification(SMSNotification s) {
        super(s);
        this.phoneNumber = s.phoneNumber;
        this.characterLimit = s.characterLimit;
    }

    void send() {
        System.out.println("\nSMS NOTIFICATION");
        System.out.println("Recipient: " + recipient);

        String sms = message;

        if (sms.length() > characterLimit) {
            sms = sms.substring(0, characterLimit);
        }

        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("Message: " + sms);
        System.out.println("Character Limit: " + characterLimit);
    }
}

class PushNotification extends Notification {
    String deviceId;
    String priority;

    PushNotification(Notification n, String deviceId,
                     String priority) {

        super(n);
        this.deviceId = deviceId;
        this.priority = priority;
    }

    // Copy constructor
    PushNotification(PushNotification p) {
        super(p);
        this.deviceId = p.deviceId;
        this.priority = p.priority;
    }

    void send() {
        System.out.println("\nPUSH NOTIFICATION");
        super.send();
        System.out.println("Device ID: " + deviceId);
        System.out.println("Priority: " + priority);
    }
}

public class NotificationService {
    public static void main(String[] args) {

        // Original notification
        Notification original = new Notification(
            "Anu",
            "Your appointment is confirmed. Please arrive on time."
        );

        // Send the same original message through three channels
        EmailNotification email = new EmailNotification(
            original.recipient, original.message,
            "Appointment Confirmation", true
        );

        SMSNotification sms = new SMSNotification(
            original, "9876543210", 30
        );

        PushNotification push = new PushNotification(
            original, "DEVICE101", "High"
        );

        // Copy an existing email notification
        EmailNotification emailCopy = new EmailNotification(email);

        emailCopy.send();
        sms.send();
        push.send();
    }
}
