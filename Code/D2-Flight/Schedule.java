import java.util.ArrayList;

public class Schedule {

    private ArrayList<Flight> flights = new ArrayList<>();

    public void addFlight(Flight flight) {
        flights.add(flight);
    }

    public void removeFlight(Flight flight) {
        flights.remove(flight);
    }

    public void printFlights() {
        for (Flight flight : flights) {
            System.out.println(flight.getFlightNumber() + " " + flight.getDepartureTime()
                    + " " + flight.getAircraft().getType());
        }
    }

    public void printPassengers(String flightNumber) {
        for (Flight flight : flights) {
            if (flight.getFlightNumber().equals(flightNumber)) {
                System.out.println("Passengers of " + flightNumber + ":");
                flight.printPassengers();
            }
        }
    }
}
