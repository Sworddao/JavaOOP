package JavaOopScenarioQn;

public class Main{
    public static void main(String[] args){

        BankAccount bacc1 = new BankAccount(123, "Sai", 448750);
        BankAccount bacc2 = new BankAccount(456, "Ing", 448650);

        bacc1.deposit(2000);
        bacc1.withdraw(1000);

        bacc2.deposit(4000);
        bacc2.withdraw(2000);

        bacc1.Finalbalance();
        bacc2.Finalbalance();

    }
}