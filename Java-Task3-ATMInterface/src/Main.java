public class Main {
    public static void main(String[] args) {
        // 1. Création de la banque
        Bank bank = new Bank();

        // 2. Ajout de comptes de démonstration (userId, pin, solde initial)
        bank.addAccount(new Account("1001", "1234", 2500.00));
        bank.addAccount(new Account("1002", "4321", 1000.00));

        // 3. Création de l'ATM connecté à la banque
        ATM atm = new ATM(bank);

        // 4. Lancement de l'interface console
        atm.start();
    }
}