// Name: Acheampong Desiree Kurang
// Student ID: 22481047
// Question: 4 - Abstraction

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class NotificationService {

    private final List<Notification> notifications = new ArrayList<>();

    public void add(Notification n) {
        if (n == null) {
            throw new IllegalArgumentException("Notification must not be null.");
        }
        notifications.add(n);
    }

    public double sendAll() {
        double total = 0.0;
        for (Notification n : notifications) {
            System.out.println(n.send());
            if (n.isValidRecipient()) {
                total += n.getCost();
            }
        }
        return total;
    }

    public int scheduleAll(String dateTime) {
        int count = 0;
        for (Notification n : notifications) {
            if (n.isValidRecipient() && n instanceof Schedulable s) {
                System.out.println(s.schedule(dateTime));
                count++;
            } else {
                String why = n.isValidRecipient() ? "not schedulable" : "invalid recipient";
                System.out.println("Skipped " + n.getChannel() + " to "
                        + n.getRecipient() + " (" + why + ")");
            }
        }
        return count;
    }
}