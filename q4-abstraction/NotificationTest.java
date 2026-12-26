
/*
 * Name: Edward Amissah Nunoo
 * Index Number: 22471365
 * Question: 4 - Abstraction
 */

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        // Valid SMS notification
        SmsNotification sms = new SmsNotification(
                "0241234567",
                "Your class starts at 9 AM."
        );

        // Long SMS notification (more than 160 characters)
        SmsNotification longSms = new SmsNotification(
                "0201234567",
                "This is a long notification message designed "
                        + "to demonstrate how the SMS service calculates "
                        + "the cost when a message exceeds the standard "
                        + "160 character limit. This message requires "
                        + "more than one SMS segment."
        );

        // Valid Email notification
        EmailNotification email = new EmailNotification(
                "edward@example.com",
                "Your assignment submission was successful."
        );

        // Valid Push notification
        PushNotification push = new PushNotification(
                "tok_1234567890",
                "You have a new notification."
        );

        // Invalid SMS recipient
        SmsNotification invalidSms = new SmsNotification(
                "1234567890",
                "This notification has an invalid number."
        );

        // Add notifications to the service
        service.add(sms);
        service.add(longSms);
        service.add(email);
        service.add(push);
        service.add(invalidSms);

        // Send all notifications
        System.out.println("=== SENDING NOTIFICATIONS ===");

        double totalCost = service.sendAll();

        System.out.printf(
                "%nTotal notification cost: GHS %.2f%n",
                totalCost
        );

        // Schedule valid schedulable notifications
        System.out.println("\n=== SCHEDULING NOTIFICATIONS ===");

        service.scheduleAll("2026-12-27 09:00");
    }
}
