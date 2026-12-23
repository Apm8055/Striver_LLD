package BehavioralPattern;

abstract class NotificationSender {

    // Template method: fixed execution order across all channels
    public final void send(String recipient, String message) {
        if (!validateRecipient(recipient)) {
            System.out.println("Invalid recipient: " + recipient);
            return;
        }
        String formattedPayload = formatMessage(recipient, message);
        deliver(recipient, formattedPayload);
        logDelivery(recipient);
    }

    protected abstract boolean validateRecipient(String recipient);
    protected abstract String formatMessage(String recipient, String message);
    protected abstract void deliver(String recipient, String payload);

    // Shared step across subclasses
    protected void logDelivery(String recipient) {
        System.out.println("Logged notification delivery for " + recipient);
    }
}

class EmailNotificationSender extends NotificationSender {

    @Override
    protected boolean validateRecipient(String recipient) {
        return recipient != null && recipient.contains("@");
    }

    @Override
    protected String formatMessage(String recipient, String message) {
        return "Subject: Alert\nBody:\n" + message + "\n-- Team";
    }

    @Override
    protected void deliver(String recipient, String payload) {
        System.out.println("Sending EMAIL to " + recipient + ":\n" + payload);
    }
}

class SmsNotificationSender extends NotificationSender {

    @Override
    protected boolean validateRecipient(String recipient) {
        return recipient != null && recipient.matches("\\+?\\d{10,15}");
    }

    @Override
    protected String formatMessage(String recipient, String message) {
        // Keep SMS concise
        return message.length() > 160 ? message.substring(0, 157) + "..." : message;
    }

    @Override
    protected void deliver(String recipient, String payload) {
        System.out.println("Sending SMS to " + recipient + ": " + payload);
    }
}

public class Main5 {
    public static void main(String[] args) {
        NotificationSender email = new EmailNotificationSender();
        email.send("alice@example.com", "Your order #1042 has shipped.");

        System.out.println("---");

        NotificationSender sms = new SmsNotificationSender();
        sms.send("+919876543210", "Your OTP is 482910. Valid for 5 minutes.");
    }
}
