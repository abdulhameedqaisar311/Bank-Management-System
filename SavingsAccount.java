public class SavingsAccount extends Account {
    public SavingsAccount(String accountNumber, String ownerName, double balance) {
        super(accountNumber, ownerName, balance);
    }
    public void withdraw(double amount) {
        if((getBalance() - amount)<500){
            System.out.println("Cannot Withdraw,Minimum Balance 500");}
        else{
            super.withdraw(amount);
        }
    }
}
