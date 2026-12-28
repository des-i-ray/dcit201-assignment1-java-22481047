// Name: Acheampong Desiree Kurang
// Student ID: 22481047
// Question: 4 - Abstraction

public class SmsNotification extends Notification implements Schedulable {

    private static final int CHARS_PER_SMS = 160;
    private static final double COST_PER_SMS = 0.05;

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        return r != null && r.matches("0[0-9]{9}");
    }

    /** GHS 0.05 for every 160 characters or part of 160 (an empty text still costs one SMS). */
    @Override
    public double getCost() {
        int length = getMessage().length();
        int parts = Math.max(1, (length + CHARS_PER_SMS - 1) / CHARS_PER_SMS);
        return parts * COST_PER_SMS;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS to " + getRecipient() + " scheduled for " + dateTime;
    }
}