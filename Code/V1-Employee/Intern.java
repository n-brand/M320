public class Intern extends Employee {

    private double fixedMonthlyPay;
    private int maxHours;
    private int hoursWorked;

    public Intern(int id, String name, double fixedMonthlyPay, int maxHours, int hoursWorked) {
        super(id, name);
        if (fixedMonthlyPay < 0) {
            throw new IllegalArgumentException("fixedMonthlyPay must be at least 0, but was " + fixedMonthlyPay);
        }
        if (maxHours <= 0) {
            throw new IllegalArgumentException("maxHours must be greater than 0, but was " + maxHours);
        }
        if (hoursWorked < 0 || hoursWorked > maxHours) {
            throw new IllegalArgumentException("hoursWorked must be between 0 and maxHours (" + maxHours + "), but was " + hoursWorked);
        }
        this.fixedMonthlyPay = fixedMonthlyPay;
        this.maxHours = maxHours;
        this.hoursWorked = hoursWorked;
    }

    public double getFixedMonthlyPay() {
        return fixedMonthlyPay;
    }

    public int getMaxHours() {
        return maxHours;
    }

    public int getHoursWorked() {
        return hoursWorked;
    }

    public double calculateMonthlyPay() {
        return fixedMonthlyPay;
    }
}
