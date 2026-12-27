/*
 * Name: Steilove Ohene-sabi
 * Student ID: 22469192
 * Question: 3 - Polymorphism
 */
public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        service.add(new SmsNotification(
                "0241234567",
                "Your examination timetable has been released."
        ));

        service.add(new EmailNotification(
                "student@gmail.com",
                "Your semester results are now available."
        ));

        service.add(new PushNotification(
                "tok_123456789",
                "You have a new faculty announcement."
        ));

        // Invalid recipient
        service.add(new SmsNotification(
                "12345",
                "This SMS should fail."
        ));

        // SMS longer than 160 characters
        String longMessage = "Important faculty announcement. ".repeat(6);

        service.add(new SmsNotification(
                "0551234567",
                longMessage
        ));

        System.out.println("===== SENDING NOTIFICATIONS =====");

        double totalCost = service.sendAll();

        System.out.printf("\nTotal Cost: GHS %.2f%n", totalCost);

        System.out.println("\n===== SCHEDULING NOTIFICATIONS =====");

        service.scheduleAll("2026-12-30 10:00");
    }
}