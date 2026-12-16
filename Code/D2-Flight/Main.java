public class Main {

    public static void main(String[] args) {
        Aircraft airbus = new Aircraft("Airbus A320", 2);
        Flight morning = new Flight("LX100", "08:30", airbus);
        Flight afternoon = new Flight("LX200", "14:00", airbus);

        Passenger marlen = new Passenger("Marlen");
        Passenger nicolas = new Passenger("Nicolas");
        Passenger anna = new Passenger("Anna");

        Schedule schedule = new Schedule();
        schedule.addFlight(morning);
        schedule.addFlight(afternoon);

        System.out.println(morning.addPassenger(marlen));
        System.out.println(morning.addPassenger(nicolas));
        System.out.println(morning.addPassenger(anna));
        afternoon.addPassenger(anna);

        schedule.printFlights();
        schedule.printPassengers("LX100");
        schedule.printPassengers("LX200");

        schedule.removeFlight(morning);
        System.out.println(marlen.getName() + " still exists");
        schedule.printFlights();
    }
}
