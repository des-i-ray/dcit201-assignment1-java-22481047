// Name: Acheampong Desiree Kurang
// Student ID: 22481047
// Question: 4 - Abstraction

import java.util.Locale;

public abstract class Notification {

    private static final int PREVIEW_LENGTH = 30;

    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = (message == null) ? "" : message;
    }

    public String getRecipient() { return recipient; }
    public String getMessage()   { return message; }

    public abstract String getChannel();
    public abstract boolean isValidRecipient();
    public abstract double getCost();

    public final String send() {
        if (!isValidRecipient()) {
            return String.format("FAILED [%s]: invalid recipient \"%s\"",
                    getChannel(), recipient);
        }
        String preview = (message.length() > PREVIEW_LENGTH)
                ? message.substring(0, PREVIEW_LENGTH) + "..."
                : message;
        return String.format(Locale.US, "SENT [%s] to %s | \"%s\" | Cost: GHS %.2f",
                getChannel(), recipient, preview, getCost());
    }
}