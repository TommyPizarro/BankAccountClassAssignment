public class CheckingAccount extends BankAccount {

    private double interestRate;

    public CheckingAccount() {
        interestRate = 0.0;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void processWithdrawal(double amount) {

        double newBalance = getBalance() - amount;

        if (newBalance < 0) {
            System.out.println("Overdraft! A $30 fee has been assessed.");
            newBalance = newBalance - 30;
        }

        double currentBalance = getBalance();

        if (newBalance < currentBalance) {
            double difference = currentBalance - newBalance;
            withdrawal(difference);
        } else {
            double difference = newBalance - currentBalance;
            deposit(difference);
        }

        System.out.println("Your new balance is: $" + getBalance());
    }

    public void displayAccount() {
        accountSummary();
        System.out.println("Interest Rate: " + interestRate + "%");
    }
}