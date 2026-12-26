import java.util.ArrayList;
import java.util.List;

public class Account {

    //Attribut privée
    private final String userId;
    private final String pin;
    private double balance;
    private List<Transaction> history;

    public Account(String userId, String pin, double initialBalance){
        this.userId = userId;
        this.pin=pin;
        this.balance = initialBalance;
        this.history = new ArrayList<>();
    }

    public String getUserId(){
        return userId;
    }

    public double getBalance(){
        return balance;
    }

    public boolean checkPin(String inputPin){
        return this.pin.equals(inputPin);
    }

    public boolean deposit(double amount){
        if (amount <= 0){
            return false;
        }else{
            balance += amount;
        }
        history.add(new Transaction("Deposit", amount, "Solde après : " + balance + " MAD"));
        return true;
    }

    public boolean withdraw(double amount){
        if (amount <= 0 || amount >balance){
            return false;
        }
        balance -= amount;
        history.add(new Transaction("Withdraw", amount, "Solde après : " + balance + " MAD"));
        return true;
    }

    public boolean transfer(Account recipient , double amount){
        if(recipient == null || amount <= 0 || amount > balance){
            return false ;
        }
        this.balance -= amount;
        this.history.add(new Transaction("Transfer", amount, "Vers le compte " + recipient.getUserId()));

        recipient.balance += amount;
        recipient.history.add(new Transaction("Received", amount, "De la part de " + this.userId));
        return true;

    }

    public void printHistory() {
        if (history.isEmpty()) {
            System.out.println("Aucune transaction pour le moment.");
            return;
        }
        System.out.println("\n--- Historique du compte " + userId + " ---");
        for (Transaction t : history) {
            System.out.println(t);
        }
    }

}