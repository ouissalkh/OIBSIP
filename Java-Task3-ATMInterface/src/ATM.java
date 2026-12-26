import java.util.Scanner;

public class ATM {
    private final Bank bank;
    private final Scanner scanner;

    // Constructeur : l'ATM reçoit la banque à laquelle il est connecté
    public ATM(Bank bank) {
        this.bank = bank;
        this.scanner = new Scanner(System.in);
    }

    // Point d'entrée de la session ATM (authentification + lancement du menu)
    public void start() {
        System.out.println("====================================");
        System.out.println("   BIENVENUE DANS L'ATM INTERFACE   ");
        System.out.println("====================================");

        Account authenticatedAccount = null;
        int attempts = 0;
        int maxAttempts = 3;

        // Boucle d'authentification (3 essais max)
        while (authenticatedAccount == null && attempts < maxAttempts) {
            System.out.print("\nUser ID : ");
            String userId = scanner.nextLine().trim();

            System.out.print("PIN : ");
            String pin = scanner.nextLine().trim();

            authenticatedAccount = bank.authenticate(userId, pin);
            attempts++;

            if (authenticatedAccount == null) {
                System.out.println("Identifiants incorrects. Essais restants : " + (maxAttempts - attempts));
            }
        }

        if (authenticatedAccount == null) {
            System.out.println("\nTrop de tentatives échouées. Session terminée.");
            return;
        }

        System.out.println("\nConnexion réussie ! Bonjour, compte " + authenticatedAccount.getUserId());
        showMenu(authenticatedAccount);
    }

    // Menu principal en boucle jusqu'au choix 5 (Quit)
    private void showMenu(Account account) {
        boolean running = true;

        while (running) {
            System.out.println("\n------------------------------------");
            System.out.println("Solde actuel : " + String.format("%.2f", account.getBalance()) + " MAD");
            System.out.println("1. Historique des transactions");
            System.out.println("2. Retrait (Withdraw)");
            System.out.println("3. Dépôt (Deposit)");
            System.out.println("4. Virement (Transfer)");
            System.out.println("5. Quitter (Quit)");
            System.out.print("Votre choix : ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    account.printHistory();
                    break;
                case "2":
                    handleWithdraw(account);
                    break;
                case "3":
                    handleDeposit(account);
                    break;
                case "4":
                    handleTransfer(account);
                    break;
                case "5":
                    System.out.println("Merci d'avoir utilisé notre ATM. À bientôt !");
                    running = false;
                    break;
                default:
                    System.out.println("Choix invalide. Veuillez entrer un chiffre entre 1 et 5.");
            }
        }
    }

    // Gestion du retrait
    private void handleWithdraw(Account account) {
        System.out.print("Montant à retirer : ");
        double amount = readAmount();
        if (account.withdraw(amount)) {
            System.out.println("Retrait réussi ! Nouveau solde : " + String.format("%.2f", account.getBalance()) + " MAD");
        } else {
            System.out.println("Retrait refusé (montant invalide ou solde insuffisant).");
        }
    }

    // Gestion du dépôt
    private void handleDeposit(Account account) {
        System.out.print("Montant à déposer : ");
        double amount = readAmount();
        if (account.deposit(amount)) {
            System.out.println("Dépôt réussi ! Nouveau solde : " + String.format("%.2f", account.getBalance()) + " MAD");
        } else {
            System.out.println("Dépôt refusé (le montant doit être supérieur à 0).");
        }
    }

    // Gestion du virement
    private void handleTransfer(Account account) {
        System.out.print("User ID du destinataire : ");
        String recipientId = scanner.nextLine().trim();

        if (recipientId.equals(account.getUserId())) {
            System.out.println("Vous ne pouvez pas effectuer un virement vers votre propre compte.");
            return;
        }

        Account recipient = bank.findAccount(recipientId);
        if (recipient == null) {
            System.out.println("Compte destinataire introuvable.");
            return;
        }

        System.out.print("Montant à transférer : ");
        double amount = readAmount();
        if (account.transfer(recipient, amount)) {
            System.out.println("Virement de " + String.format("%.2f", amount) + " MAD vers " + recipientId + " réussi !");
        } else {
            System.out.println("Virement refusé (montant invalide ou solde insuffisant).");
        }
    }

    // Utilitaire : lit un nombre sans faire planter le programme si l'utilisateur tape du texte
    private double readAmount() {
        String input = scanner.nextLine().trim();
        try {
            return Double.parseDouble(input);
        } catch (NumberFormatException e) {
            return -1; // Renvoie -1 pour que Account refuse proprement l'opération
        }
    }
}