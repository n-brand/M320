public class Vehicle {

    private String owner;
    private double cost;
    private boolean repaired;

    public Vehicle(String owner) {
        this.owner = owner;
        this.cost = 0.0;
        this.repaired = false;
    }

    public String getOwner() {
        return owner;
    }

    public double getCost() {
        return cost;
    }

    public boolean isRepaired() {
        return repaired;
    }

    public void repair(double cost) {
        this.cost = cost;
        this.repaired = true;
    }
}
