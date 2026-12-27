// Name: Agbley Dennis Kwaku
// Student ID: 22453196
// Question 4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Your lecture starts at 9 AM."));
        service.add(new EmailNotification("student@example.com", "Your registration was successful."));
        service.add(new PushNotification("tok_12345678", "You have a new announcement."));
        service.add(new SmsNotification("12345", "This recipient is invalid."));

        String longMessage = "This is a long SMS message used to demonstrate that the cost "
                + "increases when the message exceeds one hundred and sixty characters. "
                + "The SMS should therefore be charged for two message parts.";
        service.add(new SmsNotification("0559876543", longMessage));

        double totalCost = service.sendAll();
        System.out.printf("Total valid notification cost: GHS %.2f%n", totalCost);

        service.scheduleAll("2026-12-25 09:00");
    }
}
