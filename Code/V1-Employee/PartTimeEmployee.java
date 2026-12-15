public class PartTimeEmployee extends Employee {

    private double hourlyRate;
    private int hoursWorked;

    public PartTimeEmployee(int id, String name, double hourlyRate, int hoursWorked) {
        super(id, name);
        if (hourlyRate <= 0) {
            throw new IllegalArgumentException("hourlyRate must be greater than 0, but was " + hourlyRate);
        }
        if (hoursWorked < 0 || hoursWorked > 180) {
            throw new IllegalArgumentException("hoursWorked must be between 0 and 180 per month, but was " + hoursWorked);
        }
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public int getHoursWorked() {
        return hoursWorked;
    }

    public double calculateMonthlyPay() {
        return hourlyRate * hoursWorked;
    }
}
