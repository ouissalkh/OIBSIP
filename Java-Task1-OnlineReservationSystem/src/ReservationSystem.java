import java.util.HashMap;
import java.util.Map;

public class ReservationSystem {

    private final Map<String, String> users;
    private final Map<String, String> trains;
    private final Map<String, Reservation> reservations;
    private int pnrCounter;

    public ReservationSystem() {
        this.users = new HashMap<>();
        this.trains = new HashMap<>();
        this.reservations = new HashMap<>();
        this.pnrCounter = 1001;

        // Utilisateurs de test
        users.put("admin", "1234");
        users.put("ouissal", "2027");

        // Trains prédéfinis
        trains.put("T101", "Al Boraq Express");
        trains.put("T202", "Atlas Rail");
        trains.put("T303", "Oriental Night");
    }

    public boolean login(String username, String password) {
        return users.containsKey(username) && users.get(username).equals(password);

    }

    public Map<String, String> getTrains() {
        return trains;
    }

    public String getTrainName(String trainName) {
        return trains.get(trainName);
    }

    public Reservation bookTicket(String passengerName, String trainNumber,
                                  String classType, String journeyDate,
                                  String from, String to) {
        String trainName = getTrainName(trainNumber);
        if (trainName == null) {
            return null; // Train invalide
        }

        String pnr = "PNR" + pnrCounter++;
        Reservation reservation = new Reservation(
                pnr, passengerName, trainNumber, trainName, classType, journeyDate, from, to
        );
        reservations.put(pnr, reservation);
        return reservation;
    }

    public Reservation findReservation(String pnr) {
        return reservations.get(pnr);
    }

    public boolean cancelReservation(String pnr) {
        return reservations.remove(pnr) != null;
    }
}
