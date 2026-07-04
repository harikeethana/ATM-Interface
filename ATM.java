import java.util.Scanner;
public class ATM{
    private Account account;
    private Scanner sc = new Scanner(System.in);
    public ATM(){
        //create one sample account
     account = FileManager.loadAccount();
    }
    public void login(){
        System.out.println("Enter Account Number: ");
        String accNo = sc.nextLine();
        System.out.println("Enter PIN: ");
        int pin = sc.nextInt();
        if (account.getAccountNumber().equals(accNo)&&
    account.getPin() == pin) {
        System.out.println("Login Successful!");
        menu();    
        }
        else{
            System.out.println("Invalid Account Number or PIN.");
        }
    }
    public void menu(){
        int choice;
        do{
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            switch(choice){
                case 1:
                    System.out.println("Balance: " + account.getBalance());
                    break;
                case 2:
                    System.out.print("Enter amount to deposit: ");
                    double depositAmount = sc.nextDouble();
                    account.deposit(depositAmount);
                    FileManager.saveAccount(account);
                    System.out.println("Deposit Successful!");
                    System.out.println("Updated Balance: "+ account.getBalance());
                    break;
                case 3:
                    System.out.print("Enter amount to withdraw: ");
                    double withdrawAmount = sc.nextDouble();
                    if(account.withdraw(withdrawAmount)){
                        FileManager.saveAccount(account);
                        System.out.println("Withdrawal Successful!");
                        System.out.println("Remaining Balance:"+account.getBalance());
                    } else {
                        System.out.println("Insufficient Balance!");
                    }
                    break;
                case 4:
                    System.out.println("Thank you for using the ATM!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

            }while (choice !=4);
        }
    }