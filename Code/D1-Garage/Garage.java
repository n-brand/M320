public class Garage {

    private String name;

    public Garage(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void repair(Vehicle vehicle, double cost) {
        vehicle.repair(cost);
    }
}
