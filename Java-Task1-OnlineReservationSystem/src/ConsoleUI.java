import java.util.Map;
import java.util.Scanner;

public class ConsoleUI {
    private final ReservationSystem system;
    private final Scanner scanner;

    public ConsoleUI (ReservationSystem system) {
        this.system = system;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("=========================================");
        System.out.println("   ONLINE RESERVATION SYSTEM (TRAINS)    ");
        System.out.println("=========================================");

        if(!loginScreen()) {
            System.out.println("Trop de tentatives échouées.");
        }
        showMenu();
    }

    private boolean loginScreen() {
        int attempts = 0;
        int maxAttempts = 3;
        while (attempts < maxAttempts) {
            System.out.println("Nom d'utilisateur (Login) : ");
            String username = scanner.nextLine().trim();

            System.out.println("Mot de passe (Password) : ");
            String password = scanner.nextLine().trim();

            if(system.login(username, password)) {
                System.out.println("Connexion réussie ! Bienvenue, " + username + ".");
                return true;
            }

            attempts++;
            System.out.println("Identifiants incorrects. Essais restants : " + (maxAttempts - attempts));


        }
        return false;
    }

    private void showMenu() {
        boolean running =  true;

        while (running){
            System.out.println("\n-----------------------------------------");
            System.out.println("1. Réserver un biller (Make Reservation)");
            System.out.println("2. Annuler un billet (Cancel Reservation)");
            System.out.println("3. Quitter (Exit)");
            System.out.println(" Votre choix : ");

            String choice = scanner.nextLine().trim();

            switch(choice) {
                case "1":
                    handleReservation();
                    break;
                case "2":
                    handleCancellation();
                    break;
                case "3":
                    System.out.println("Merci d'avoir utilisé Online Reservation System. À bientôt !");
                    running = false;
                    break;
                default:
                    System.out.println("Choix invalide. Veuillez entrer 1, 2 ou 3.");

            }
        }
    }

    //formulaire de réservation
    private void handleReservation() {
        System.out.println("-- Trains disponibles --");
        for (Map.Entry<String, String> entry : system.getTrains().entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
            System.out.print("\nNom du passager : ");
            String passengerName = scanner.nextLine().trim();

            System.out.print("Numéro du train (ex: T101) : ");
            String trainNumber = scanner.nextLine().trim().toUpperCase();

            String trainName = system.getTrainName(trainNumber);
            if (trainName == null) {
                System.out.println("Numéro de train invalide. Réservation annulée.");
                return;
            }
            System.out.println("Train sélectionné : " + trainName);

            System.out.print("Classe (1st Class / 2nd Class) : ");
            String classType = scanner.nextLine().trim();

            System.out.print("Date du voyage (ex: 2027-01-10) : ");
            String journeyDate = scanner.nextLine().trim();

            System.out.print("Gare de départ (From) : ");
            String from = scanner.nextLine().trim();

            System.out.print("Gare d'arrivée (To) : ");
            String to = scanner.nextLine().trim();

            Reservation reservation = system.bookTicket(
                    passengerName, trainNumber, classType, journeyDate, from, to
            );

            System.out.println("\nRéservation confirmée !");
            System.out.println(reservation);
        }
    }

        private void handleCancellation() {
            System.out.print("\nEntrez votre numéro PNR (ex: PNR1001) : ");
            String pnr = scanner.nextLine().trim().toUpperCase();

            Reservation reservation = system.findReservation(pnr);
            if (reservation == null) {
                System.out.println("Aucune réservation trouvée pour le PNR : " + pnr);
                return;
            }

            System.out.println("\nRéservation trouvée :");
            System.out.println(reservation);

            System.out.print("Confirmer l'annulation ? (O/N) : ");
            String confirm = scanner.nextLine().trim().toUpperCase();

            if (confirm.equals("O") || confirm.equals("OUI") || confirm.equals("OK")) {
                system.cancelReservation(pnr);
                System.out.println("La réservation " + pnr + " a été annulée avec succès.");
            } else {
                System.out.println("Annulation abandonnée.");
            }
        }
    }

