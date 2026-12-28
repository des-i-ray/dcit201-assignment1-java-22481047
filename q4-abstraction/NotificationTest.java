// Name: Acheampong Desiree Kurang
// Student ID: 22481047
// Question: 4 - Abstraction

import java.util.Locale;

public class NotificationTest {
    public static void main(String[] args) {
        String longText = "Reminder: end of semester exams begin on Monday. "
                + "Bring your student ID and arrive 30 minutes early. ".repeat(4);

        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Lectures resume on Monday at 8am."));
        service.add(new SmsNotification("0551234890", longText));
        service.add(new EmailNotification("ama.mensah@school.edu.gh", "Your results are ready."));
        service.add(new PushNotification("tok_abc123def456", "Library closes at 6pm today."));
        
        service.add(new SmsNotification("12345", "This number is wrong."));
        service.add(new EmailNotification("kofi.school.edu", "No @ in this address."));
        service.add(new PushNotification("tok_short", "Token is too short."));

        System.out.println("Long SMS length: " + longText.length() + " characters\n");

        System.out.println("sendAll()");
        double total = service.sendAll();
        System.out.printf(Locale.US, "%nTotal cost of valid notifications: GHS %.2f%n", total);

        System.out.println("scheduleAll()");
        int scheduled = service.scheduleAll("2027-01-05 08:00");
        System.out.println("Scheduled: " + scheduled);
    }
}