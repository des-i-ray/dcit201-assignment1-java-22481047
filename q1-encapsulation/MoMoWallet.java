// Name: Acheampong Desiree Kurang
// Student ID: 22481047
// Question: 1 - Encapsulation

import java.util.Locale;

/**
 * Creating a mobile money wallet with balance and PIN being private.
 * Every change must go through methods that check the rules.
 */
public class MoMoWallet {

    public static final double DAILY_LIMIT = 5000.0;

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (ownerName == null || ownerName.trim().isEmpty()) {
            throw new IllegalArgumentException("Owner name must not be empty.");
        }
        if (!isValidPhone(phoneNumber)) {
            throw new IllegalArgumentException(
                    "Phone number must be 10 digits starting with 0.");
        }
        if (!isValidPin(pin)) {
            throw new IllegalArgumentException("PIN must be exactly 4 digits.");
        }
        this.ownerName = ownerName.trim();
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }
    private static boolean isValidPhone(String phone) {
        return phone != null && phone.matches("0[0-9]{9}");
    }

    private static boolean isValidPin(String pin) {
        return pin != null && pin.matches("[0-9]{4}");
    }

    private static boolean isValidAmount(double amount) {
        return amount > 0 && !Double.isNaN(amount) && !Double.isInfinite(amount);
    }

    private boolean pinMatches(String attempt) {
        return attempt != null && this.pin.equals(attempt);
    }

    public boolean deposit(double amount) {
        if (!isValidAmount(amount)) {
            return false;
        }
        balance += amount;
        transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String pin) {
        if (!pinMatches(pin)) return false;
        if (!isValidAmount(amount)) return false;
        if (amount > balance) return false;
        if (withdrawnToday + amount > DAILY_LIMIT) return false;

        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;
    }

    /**
     * Uses this wallet's withdraw() and the receiver's deposit().
     * The sender's withdraw() counts as the sender's one transaction,
     * and the receiver's deposit() counts as the receiver's one transaction.
     */
    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to == null) return false;
        if (to == this) return false;

        if (!withdraw(amount, pin)) {
            return false;
        }
        to.deposit(amount);
        return true;
    }

    public boolean changePin(String oldPin, String newPin) {
        if (!pinMatches(oldPin)) return false;
        if (!isValidPin(newPin)) return false;
        this.pin = newPin;
        return true;
    }

    public String getOwnerName()      { return ownerName; }
    public String getPhoneNumber()    { return phoneNumber; }
    public double getBalance()        { return balance; }
    public int getTransactionCount()  { return transactionCount; }

    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%s (%s): GHS %.2f",
                ownerName, getMaskedPhone(), balance);
    }
}