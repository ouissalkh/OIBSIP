public class Reservation {

    private final String pnr;
    private final String passengerName;
    private final String trainNumber;
    private final String trainName;
    private final String classType;
    private final String journeyDate;
    private final String from;
    private final String to;

    public Reservation(String pnr, String passengerName, String trainNumber, String trainName, String classType,String journeyDate, String from, String to) {
        this.pnr = pnr;
        this.passengerName = passengerName;
        this.trainNumber = trainNumber;
        this.trainName = trainName;
        this.classType = classType;
        this.journeyDate = journeyDate;
        this.from = from;
        this.to = to;
    }


    public String getPnr() {
        return pnr;
    }

    @Override
    public String toString() {
        return "------------------------------------\n" +
                "PNR          : " + pnr + "\n" +
                "Passager     : " + passengerName + "\n" +
                "Train        : " + trainNumber + " - " + trainName + "\n" +
                "Classe       : " + classType + "\n" +
                "Date         : " + journeyDate + "\n" +
                "Trajet       : " + from + " -> " + to + "\n" +
                "------------------------------------";
    }

}
