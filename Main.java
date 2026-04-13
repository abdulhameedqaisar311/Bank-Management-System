import  java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank("Bank");
        Scanner input = new Scanner(System.in);

        while(true){
            System.out.println("--------Welcome to Bank Management System--------");
            System.out.println("1.Create Account");
            System.out.println("2.Deposit");
            System.out.println("3.Withdraw");
            System.out.println("4.Check Balance");
            System.out.println("5.Display All Customers");
            System.out.println("6.Exit");
            System.out.println("Enter your choice: ");
            int choice = input.nextInt();
            input.nextLine();
            switch(choice){
                case 1:
                    System.out.println("Enter Name: ");
                    String name = input.nextLine();
                    System.out.println("Enter CNIC: ");
                    String cnic = input.nextLine();
                    System.out.println("Enter Account Number: ");
                    String accountNumber = input.nextLine();
                    System.out.println("Enter Initial Balance: ");
                    double balance = input.nextDouble();
                    input.nextLine(); // clear buffer again
                    System.out.println("1. Savings  2. Current");
                    int type = input.nextInt();
                    input.nextLine();
                    Account account = null;
                    if(type == 1){
                         account = new SavingsAccount(accountNumber, name, balance);
                    }
                    if(type == 2){
                        account = new CurrentAccount(accountNumber, name, balance);
                    }
                    Customer newCustomer = new Customer(name,cnic,account);
                    bank.addCustomer(newCustomer);
                    break;
                    case 2:
                        System.out.println("Enter Account Number: ");
                        String accountNumber2 = input.nextLine();
                        Account account1 = bank.findAccount(accountNumber2);
                        if(account1 == null){
                            System.out.println("Account not found");
                        }
                        else{
                            System.out.println("Enter Amount: ");
                            double  amount = input.nextDouble();
                            input.nextLine();
                            account1.deposit(amount);
                        }
                        break;
                case 3:
                    System.out.println("Enter Account Number: ");
                    String accountNumber3 = input.nextLine();
                    Account account2 = bank.findAccount(accountNumber3);
                    if(account2 == null){
                        System.out.println("Account not found");
                    }
                    else{
                        System.out.println("Enter Amount: ");
                        double  amount = input.nextDouble();
                        account2.withdraw(amount);
                    }
                    break;
                    case 4:
                        System.out.println("Enter Account Number: ");
                        String accountNumber4 = input.nextLine();
                        Account account3 = bank.findAccount(accountNumber4);
                        if(account3 == null){
                            System.out.println("Account not found");
                        }
                        else{
                            System.out.println(account3.getBalance());
                        }
                        break;
                case 5:
                    bank.displayAll();
                    break;
                    case 6:
                        System.out.println("GoodBye! Thank You for Using our Services.");
                        return;
                        default:
                            System.out.println("Invalid choice! Try again");

            }
        }
    }
}