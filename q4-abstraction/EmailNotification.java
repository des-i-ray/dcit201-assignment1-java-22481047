// Name: Acheampong Desiree Kurang
// Student ID: 22481047
// Question: 4 - Abstraction

public class EmailNotification extends Notification implements Schedulable {

    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        if (r == null) return false;
        int at = r.indexOf('@');
        if (at <= 0 || at != r.lastIndexOf('@')) return false;
        int dot = r.indexOf('.', at);
        return dot > at + 1 && dot < r.length() - 1;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Email to " + getRecipient() + " scheduled for " + dateTime;
    }
}