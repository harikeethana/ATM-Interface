import java.io.*;
public class FileManager {
    private static final String FILE_NAME = "account.txt";
    public static void saveAccount(Account account){
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))){
            writer.write(account.getAccountNumber());
            writer.newLine();
            writer.write(String.valueOf(account.getPin()));
            writer.newLine();
            writer.write(String.valueOf(account.getBalance()));
            System.out.println("Account data saved successfully.");
        }
        catch(IOException e){
            System.out.println("Error saving account data.");
        }
    }
   public static Account loadAccount(){
    try(BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))){
        String accountNumber = reader.readLine();
        int pin = Integer.parseInt(reader.readLine());
        double balance = Double.parseDouble(reader.readLine());
        return new Account(accountNumber,pin,balance);

    }
    catch(IOException e){
        System.out.println("No previous account data found.");
        return new Account("123456",1234,5000);
    }
   } 
}
    
