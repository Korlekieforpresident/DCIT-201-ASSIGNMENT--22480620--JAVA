
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Lab starts at 9 am."));
        service.add(new EmailNotification("ama@example.org", "Your results are available."));
        service.add(new PushNotification("tok_12345678", "New course material"));
        service.add(new SmsNotification("123", "Invalid phone"));
        service.add(new EmailNotification("ama.test@example", "Invalid email"));
        service.add(new PushNotification("tok_short", "Invalid token"));
        String reminder = "The programming lab has moved to room 12. Please bring your laptop, "
                + "student ID and a copy of your Java project. Arrive ten minutes early to "
                + "check that your program compiles before the demonstration.";
        service.add(new SmsNotification("0204567890", reminder));
        double total = service.sendAll();
        if (Math.abs(total - 0.15) > 0.00001) throw new AssertionError("Unexpected total");
        System.out.printf(java.util.Locale.ROOT, "Total cost: GHS %.2f%n", total);
        service.scheduleAll("2027-01-12 08:00");
    }
}
