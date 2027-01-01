public class ReservationMain {
    public static void main(String[] args) {

        ReservationSystem system = new ReservationSystem();


        ConsoleUI ui = new ConsoleUI(system);


        ui.start();
    }
}
