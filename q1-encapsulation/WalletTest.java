// Name: Agbley Dennis Kwaku
// Student ID: 22453196
// Question 1

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kwaku = new MoMoWallet("Dennis Agbley", "0559876543", "5678");

        System.out.println("Valid deposit: " + ama.deposit(6000));
        System.out.println("Invalid deposit: " + ama.deposit(0));
        System.out.println("Wrong PIN withdrawal: " + ama.withdraw(500, "0000"));
        System.out.println("Successful withdrawal: " + ama.withdraw(500, "1234"));
        System.out.println("Transfer: " + ama.transfer(kwaku, 1000, "1234"));
        System.out.println("Withdrawal above balance: " + kwaku.withdraw(10000, "5678"));
        System.out.println("Withdrawal breaking daily limit: " + ama.withdraw(5000, "1234"));
        System.out.println("PIN change: " + ama.changePin("1234", "4321"));
        System.out.println("Withdrawal with new PIN: " + ama.withdraw(500, "4321"));

        try {
            new MoMoWallet("Invalid User", "1234567890", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: " + e.getMessage());
        }

        System.out.println(ama);
        System.out.println(kwaku);
    }
}
