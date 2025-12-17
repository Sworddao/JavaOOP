package JavaOopScenarioQn;

public class BankAccount{
    
    int accountNumber;
    String holderName;
    double balance;
    
    BankAccount(int accountNumber, String holderName, double balance){
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }
    
    void deposit(double amount){
        balance += amount;
    }
    
    void withdraw(double amount){
        if(amount <= balance){
            balance -= amount;
        }else{
            System.out.println("Insufficient balance for " + holderName);
        }
    }
    
    void Finalbalance(){
        System.out.println("Account Holder: " + holderName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Current Balance: " + balance);
        System.out.println();
    }
}