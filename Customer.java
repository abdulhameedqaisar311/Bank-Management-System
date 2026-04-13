public class Customer {
    private String name;
    private String cnic;
    private Account account;

    public Customer(String name, String cnic, Account account) {
        this.name = name;
        this.cnic = cnic;
        this.account = account;
    }

    public String getName() {
        return name;
    }

    public String getCnic() {
        return cnic;
    }

    public Account getAccount() {
        return account;
    }
    public void displayDetails(){
        System.out.println("Name: "+name);
        System.out.println("CNIC: "+cnic);
        account.display();
    }

}
