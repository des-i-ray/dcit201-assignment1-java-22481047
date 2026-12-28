// Name: Acheampong Desiree Kurang
// Student ID: 22481047
// Question: 4 - Abstraction

public class PushNotification extends Notification {

    public PushNotification(String deviceToken, String message) {
        super(deviceToken, message);
    }

    @Override
    public String getChannel() {
        return "Push";
    }

    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        return r != null && r.startsWith("tok_") && r.length() >= 12;
    }

    @Override
    public double getCost() {
        return 0.0;
    }
}