package src;
import src.Question;
import src.User;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class ExamSystem {
    private static final int EXAM_DURATION_SECONDS = 60; // 1 minute pour tester facilement

    private final Map<String, User> users;
    private final List<Question> questions;
    private final Scanner scanner;

    public ExamSystem() {
        this.users = new HashMap<>();
        this.questions = new ArrayList<>();
        this.scanner = new Scanner(System.in);

        // Comptes de démonstration
        users.put("Jack", new User("Jack", "2027", "Jack mark"));
        users.put("admin", new User("admin", "1234", "Admin User"));

        loadQuestions();
    }

    // Charge la banque de questions QCM
    private void loadQuestions() {
        questions.add(new Question(
                "Quel mot-clé empêche la modification d'une variable après son initialisation en Java ?",
                new String[]{"A. static", "B. final", "C. const", "D. private"},
                1
        ));
        questions.add(new Question(
                "Quelle méthode permet de comparer le contenu de deux objets String en Java ?",
                new String[]{"A. ==", "B. compare()", "C. equals()", "D. matches()"},
                2
        ));
        questions.add(new Question(
                "Quel principe POO consiste à cacher les attributs internes avec private ?",
                new String[]{"A. Encapsulation", "B. Héritage", "C. Polymorphisme", "D. Abstraction"},
                0
        ));
        questions.add(new Question(
                "Quelle structure stocke des paires clé-valeur en Java ?",
                new String[]{"A. ArrayList", "B. HashSet", "C. LinkedList", "D. HashMap"},
                3
        ));
        questions.add(new Question(
                "Quel composant exécute le bytecode Java (.class) ?",
                new String[]{"A. JDK", "B. JVM", "C. javac", "D. IDE"},
                1
        ));
    }

    // Point d'entrée du système
    public void start() {
        System.out.println("=========================================");
        System.out.println("      ONLINE EXAMINATION SYSTEM          ");
        System.out.println("=========================================");

        User currentUser = loginScreen();
        if (currentUser == null) {
            System.out.println("\nTrop de tentatives échouées. Fermeture de la session.");
            return;
        }

        showMenu(currentUser);
    }

    // Authentification (3 essais maximum)
    private User loginScreen() {
        int attempts = 0;
        int maxAttempts = 3;

        while (attempts < maxAttempts) {
            System.out.print("\nNom d'utilisateur : ");
            String username = scanner.nextLine().trim();

            System.out.print("Mot de passe      : ");
            String password = scanner.nextLine().trim();

            User user = users.get(username);
            if (user != null && user.checkPassword(password)) {
                System.out.println("\nConnexion réussie ! Bienvenue, " + user.getFullName() + ".");
                return user;
            }

            attempts++;
            System.out.println("Identifiants incorrects. Essais restants : " + (maxAttempts - attempts));
        }
        return null;
    }

    // Menu principal après connexion
    private void showMenu(User user) {
        boolean loggedIn = true;

        while (loggedIn) {
            System.out.println("\n-----------------------------------------");
            System.out.println("Étudiant : " + user.getFullName());
            System.out.println("1. Passer l'examen (Start Exam)");
            System.out.println("2. Modifier profil / mot de passe (Update Profile)");
            System.out.println("3. Se déconnecter (Logout)");
            System.out.print("Votre choix : ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    takeExam(user);
                    break;
                case "2":
                    updateProfile(user);
                    break;
                case "3":
                    System.out.println("Déconnexion réussie. À bientôt, " + user.getFullName() + " !");
                    loggedIn = false;
                    break;
                default:
                    System.out.println("Choix invalide. Veuillez entrer 1, 2 ou 3.");
            }
        }
    }

    // Déroulement de l'examen avec minuteur et soumission automatique
    private void takeExam(User user) {
        System.out.println("\n--- Début de l'examen ---");
        System.out.println("Nombre de questions : " + questions.size());
        System.out.println("Durée maximale      : " + EXAM_DURATION_SECONDS + " secondes");
        System.out.println("Répondez par A, B, C ou D.\n");

        long startTimeMillis = System.currentTimeMillis();
        long endTimeMillis = startTimeMillis + (EXAM_DURATION_SECONDS * 1000L);
        int score = 0;

        for (int i = 0; i < questions.size(); i++) {
            long remainingSeconds = (endTimeMillis - System.currentTimeMillis()) / 1000;
            if (remainingSeconds <= 0) {
                System.out.println("\n⏰ Temps écoulé ! Soumission automatique de l'examen.");
                break;
            }

            Question q = questions.get(i);
            System.out.println("Question " + (i + 1) + "/" + questions.size() +
                    " (Temps restant : " + remainingSeconds + "s)");
            System.out.println(q.getText());
            for (String option : q.getOptions()) {
                System.out.println("  " + option);
            }

            System.out.print("Votre réponse (A/B/C/D) : ");
            String answer = scanner.nextLine().trim().toUpperCase();

            // Vérifie si le temps s'est écoulé pendant la saisie
            if (System.currentTimeMillis() > endTimeMillis) {
                System.out.println("\n⏰ Temps écoulé pendant la réponse ! Soumission automatique.");
                break;
            }

            int answerIndex = convertAnswerToIndex(answer);
            if (answerIndex != -1 && q.isCorrect(answerIndex)) {
                score++;
            }
            System.out.println();
        }

        System.out.println("=========================================");
        System.out.println("           RÉSULTAT DE L'EXAMEN          ");
        System.out.println("=========================================");
        System.out.println("Candidat : " + user.getFullName());
        System.out.println("Score    : " + score + " / " + questions.size());
    }

    // Convertit A/B/C/D en index 0/1/2/3 (-1 si invalide)
    private int convertAnswerToIndex(String answer) {
        switch (answer) {
            case "A": return 0;
            case "B": return 1;
            case "C": return 2;
            case "D": return 3;
            default:  return -1;
        }
    }

    // Mise à jour du nom complet et du mot de passe
    private void updateProfile(User user) {
        System.out.println("\n--- Mise à jour du profil ---");
        System.out.print("Nouveau nom complet (laisser vide pour conserver) : ");
        String newName = scanner.nextLine();
        if (!newName.trim().isEmpty()) {
            user.setFullName(newName);
            System.out.println("Nom mis à jour : " + user.getFullName());
        }

        System.out.print("Ancien mot de passe (laisser vide pour ne pas changer) : ");
        String oldPassword = scanner.nextLine().trim();
        if (!oldPassword.isEmpty()) {
            if (user.checkPassword(oldPassword)) {
                System.out.print("Nouveau mot de passe : ");
                String newPassword = scanner.nextLine().trim();
                if (!newPassword.isEmpty()) {
                    user.setPassword(newPassword);
                    System.out.println("Mot de passe mis à jour avec succès !");
                } else {
                    System.out.println("Mot de passe vide : aucun changement effectué.");
                }
            } else {
                System.out.println("Ancien mot de passe incorrect. Modification refusée.");
            }
        }
    }
}