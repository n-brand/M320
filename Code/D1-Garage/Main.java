public class Main {

    public static void main(String[] args) {
        Garage garage = new Garage("Mueller Garage");
        Vehicle marlenVehicle = new Vehicle("Marlen");
        Vehicle nicolasVehicle = new Vehicle("Nicolas");

        System.out.println(garage.getName());
        System.out.println("Marlen repaired: " + marlenVehicle.isRepaired());
        System.out.println("Nicolas repaired: " + nicolasVehicle.isRepaired());

        garage.repair(marlenVehicle, 350.0);

        System.out.println("Marlen repaired: " + marlenVehicle.isRepaired());
        System.out.println("Marlen cost: " + marlenVehicle.getCost());
        System.out.println("Nicolas repaired: " + nicolasVehicle.isRepaired());
        System.out.println("Nicolas cost: " + nicolasVehicle.getCost());

        double cost = 120.0;
        String owner = nicolasVehicle.getOwner();
        garage.repair(nicolasVehicle, cost);
        System.out.println(owner + " pays " + nicolasVehicle.getCost());
    }
}
