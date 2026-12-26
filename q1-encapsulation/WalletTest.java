// Name: Benn Clark Bentil  Student ID: 22465453  Question 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0559876543", "4321");

        System.out.println("Deposit 8000: " + ama.deposit(8000));
        System.out.println("Deposit -50 (should fail): " + ama.deposit(-50));
        System.out.println("Withdraw with wrong PIN (should fail): " + ama.withdraw(100, "0000"));
        System.out.println("Withdraw 500: " + ama.withdraw(500, "1234"));
        System.out.println("Transfer 300 to Kofi: " + ama.transfer(kofi, 300, "1234"));
        System.out.println("Transfer to null (should fail): " + ama.transfer(null, 10, "1234"));
        System.out.println("Transfer to self (should fail): " + ama.transfer(ama, 10, "1234"));
        System.out.println("Kofi withdraws 1000 (more than balance, should fail): " + kofi.withdraw(1000, "4321"));
        System.out.println("Withdraw 4500 (breaks daily limit, should fail): " + ama.withdraw(4500, "1234"));
        System.out.println("Change PIN with wrong old PIN (should fail): " + ama.changePin("0000", "5678"));
        System.out.println("Change PIN to 12 (should fail): " + ama.changePin("1234", "12"));
        System.out.println("Change PIN to 5678: " + ama.changePin("1234", "5678"));
        System.out.println("Old PIN after change (should fail): " + ama.withdraw(10, "1234"));

        try {
            new MoMoWallet("Bad Number", "12345", "1111");
            System.out.println("ERROR: invalid phone number was accepted");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: " + e.getMessage());
        }

        System.out.println(ama);
        System.out.println(kofi);
        System.out.println("Ama transactions: " + ama.getTransactionCount());
        System.out.println("Kofi transactions: " + kofi.getTransactionCount());
    }
}
