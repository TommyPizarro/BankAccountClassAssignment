public class CheckingAccountTest {
    public static void main(String[] args) {

        CheckingAccount myAccount = new CheckingAccount();

        // Set basic info
        myAccount.setFirstName("Tommy");
        myAccount.setLastName("Pizarro");
        myAccount.setAccountID(12345);
        myAccount.setInterestRate(1.5);

        // Deposit some money
        myAccount.deposit(100);

        // Show account info
        System.out.println("Starting Account Info:");
        myAccount.displayAccount();

        // Attempt a withdrawal that causes overdraft
        System.out.println("\nTrying to withdraw $150");
        myAccount.processWithdrawal(150);

        // Show final info
        System.out.println("\nFinal Account Info:");
        myAccount.displayAccount();
    }
}