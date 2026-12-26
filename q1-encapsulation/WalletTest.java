
/*
 * Name: [Your Name]
 * Student ID: [Your Student ID]
 * Question: 1 - Encapsulation
 */

public class WalletTest {

    public static void main(String[] args) {

        MoMoWallet wallet1 =
                new MoMoWallet("Ama Mensah", "0241234567", "1234");

        MoMoWallet wallet2 =
                new MoMoWallet("Kojo Asare", "0209876543", "5678");

        // Valid deposit
        System.out.println("Valid deposit: "
                + wallet1.deposit(4000));

        // Invalid deposit
        System.out.println("Invalid deposit: "
                + wallet1.deposit(-100));

        // Wrong PIN withdrawal
        System.out.println("Wrong PIN withdrawal: "
                + wallet1.withdraw(500, "9999"));

        // Successful withdrawal
        System.out.println("Successful withdrawal: "
                + wallet1.withdraw(1000, "1234"));

        // Successful transfer
        System.out.println("Successful transfer: "
                + wallet1.transfer(wallet2, 500, "1234"));

        // Withdrawal larger than balance
        System.out.println("Excessive withdrawal: "
                + wallet2.withdraw(5000, "5678"));

        // Daily limit test
        System.out.println("Daily limit test: "
                + wallet1.withdraw(4000, "1234"));

        // Change PIN
        System.out.println("PIN change: "
                + wallet1.changePin("1234", "4321"));

        // Invalid phone number test
        try {
            MoMoWallet wallet3 =
                    new MoMoWallet("Kofi", "1234567890", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: "
                    + e.getMessage());
        }

        // Print final wallet details
        System.out.println("\nFinal Wallet Details:");
        System.out.println(wallet1);
        System.out.println(wallet2);
    }
}
