import java.util.ArrayList;
public class Bank {
    String bankName;
    ArrayList<Customer>customers;

    public Bank(String bankName){
        this.bankName=bankName;
        customers = new ArrayList<>();
    }

    public void addCustomer(Customer c){
        customers.add(c);
    }
    public Account findAccount(String accountNumber){
        for(Customer c:customers){
            if(c.getAccount().getAccountNumber().equals(accountNumber)){
                return c.getAccount();
            }
        }
        return null;
    }
    public void displayAll(){
        for(Customer c:customers){
            c.displayDetails();
        }
    }


}
