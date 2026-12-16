import java.util.ArrayList;

public class Flight {

    private String flightNumber;
    private String departureTime;
    private Aircraft aircraft;
    private ArrayList<Passenger> passengers = new ArrayList<>();

    public Flight(String flightNumber, String departureTime, Aircraft aircraft) {
        this.flightNumber = flightNumber;
        this.departureTime = departureTime;
        this.aircraft = aircraft;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public Aircraft getAircraft() {
        return aircraft;
    }

    public boolean addPassenger(Passenger passenger) {
        if (passengers.size() >= aircraft.getSeatCount()) {
            return false;
        }
        passengers.add(passenger);
        return true;
    }

    public void printPassengers() {
        for (Passenger passenger : passengers) {
            System.out.println("  " + passenger.getName());
        }
    }
}
