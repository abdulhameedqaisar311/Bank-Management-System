public class CurrentAccount extends Account {
    public CurrentAccount(String accountNumber, String ownerName, double balance) {
        super(accountNumber, ownerName, balance);
    }
    public void withdraw(double amount) {
        if((getBalance()-amount)<-10000){
            System.out.println("Credit Limit Exceeded,Maximum Overdraft is 10000");
        }
        else{
            super.withdraw(amount);
        }
    }
}
