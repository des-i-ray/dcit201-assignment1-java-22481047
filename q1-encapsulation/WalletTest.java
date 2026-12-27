// Name: Acheampong Desiree Kurang
// Student ID: 22481047
// Question: 1 - Encapsulation

public class WalletTest {

    private static void show(String label, boolean result) {
        System.out.println(label + " -> " + (result ? "SUCCESS" : "REJECTED"));
    }

    public static void main(String[] args) {
        MoMoWallet ama  = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0551234890", "4321");

        System.out.println("Deposits");
        show("Ama deposits 10000", ama.deposit(10000));
        show("Ama deposits -50 (invalid)", ama.deposit(-50));
        show("Kofi deposits 500", kofi.deposit(500));

        System.out.println("Withdrawals ");
        show("Ama withdraws 100 with wrong PIN", ama.withdraw(100, "0000"));
        show("Ama withdraws 300 with correct PIN", ama.withdraw(300, "1234"));

        System.out.println("Transfer");
        show("Ama sends 700 to Kofi", ama.transfer(kofi, 700, "1234"));
        show("Ama sends to herself", ama.transfer(ama, 10, "1234"));
        show("Ama sends to null", ama.transfer(null, 10, "1234"));

        System.out.println("Limits");
        show("Ama withdraws 20000 (more than balance)", ama.withdraw(20000, "1234"));
        // withdrawn so far today: 300 + 700 = 1000, so 4500 would reach 5500
        show("Ama withdraws 4500 (breaks daily limit of 5000)", ama.withdraw(4500, "1234"));

        System.out.println("PIN change");
        show("Ama changes PIN with wrong old PIN", ama.changePin("9999", "5678"));
        show("Ama changes PIN to 12 (not 4 digits)", ama.changePin("1234", "12"));
        show("Ama changes PIN 1234 -> 5678", ama.changePin("1234", "5678"));
        show("Ama withdraws 50 with old PIN", ama.withdraw(50, "1234"));
        show("Ama withdraws 50 with new PIN", ama.withdraw(50, "5678"));

        System.out.println("Invalid phone number");
        try {
            new MoMoWallet("Yaw Asare", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("Yaw Asare", "0241234567", "12a4");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("Final state");
        System.out.println(ama  + "  | transactions: " + ama.getTransactionCount());
        System.out.println(kofi + "  | transactions: " + kofi.getTransactionCount());
    }
}