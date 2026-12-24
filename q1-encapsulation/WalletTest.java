// Name: Dennis Groos
// Student ID: 10963604
// Question 1: Test program for MoMoWallet

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "4321");

        System.out.println("--- Deposits ---");
        System.out.println("Deposit 8000 (valid): " + ama.deposit(8000));
        System.out.println("Deposit -50 (invalid): " + ama.deposit(-50));
        System.out.println("Deposit 0 (invalid): " + ama.deposit(0));

        System.out.println("\n--- Withdrawals ---");
        System.out.println("Withdraw 200 with wrong PIN: " + ama.withdraw(200, "0000"));
        System.out.println("Withdraw 200 with correct PIN: " + ama.withdraw(200, "1234"));
        System.out.println("Withdraw -10 (invalid): " + ama.withdraw(-10, "1234"));
        System.out.println("Withdraw 50000 (more than balance): " + ama.withdraw(50000, "1234"));

        System.out.println("\n--- Transfers ---");
        System.out.println("Transfer 1000 to Kofi: " + ama.transfer(kofi, 1000, "1234"));
        System.out.println("Transfer to null: " + ama.transfer(null, 100, "1234"));
        System.out.println("Transfer to the same wallet: " + ama.transfer(ama, 100, "1234"));

        // 1200 of the 5000 limit is used, so 3800 is left for today
        System.out.println("\n--- Daily limit ---");
        System.out.println("Withdraw 4000 (over the limit): " + ama.withdraw(4000, "1234"));
        System.out.println("Transfer 4000 (over the limit): " + ama.transfer(kofi, 4000, "1234"));
        System.out.println("Withdraw 3800 (exactly the limit): " + ama.withdraw(3800, "1234"));

        System.out.println("\n--- PIN change ---");
        System.out.println("Wrong old PIN: " + kofi.changePin("9999", "5678"));
        System.out.println("New PIN too short: " + kofi.changePin("4321", "56"));
        System.out.println("Valid change: " + kofi.changePin("4321", "5678"));
        System.out.println("Withdraw 100 with old PIN: " + kofi.withdraw(100, "4321"));
        System.out.println("Withdraw 100 with new PIN: " + kofi.withdraw(100, "5678"));

        System.out.println("\n--- Invalid wallets ---");
        try {
            new MoMoWallet("Yaw Asante", "12345", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("Yaw Asante", "0551234567", "12");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("\n--- Getters ---");
        System.out.println("Owner: " + ama.getOwnerName());
        System.out.println("Phone: " + ama.getPhoneNumber());
        System.out.println("Masked phone: " + ama.getMaskedPhone());
        System.out.println("Balance: " + ama.getBalance());

        System.out.println("\n--- Final wallets ---");
        System.out.println(ama + " | Transactions: " + ama.getTransactionCount());
        System.out.println(kofi + " | Transactions: " + kofi.getTransactionCount());
    }
}
