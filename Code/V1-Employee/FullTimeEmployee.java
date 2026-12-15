public class FullTimeEmployee extends Employee {

    private double monthlySalary;
    private double bonusAmount;
    private boolean bonusEligible;

    public FullTimeEmployee(int id, String name, double monthlySalary, double bonusAmount, boolean bonusEligible) {
        super(id, name);
        if (monthlySalary <= 0) {
            throw new IllegalArgumentException("monthlySalary must be greater than 0, but was " + monthlySalary);
        }
        if (bonusAmount < 0) {
            throw new IllegalArgumentException("bonusAmount must be at least 0, but was " + bonusAmount);
        }
        this.monthlySalary = monthlySalary;
        this.bonusAmount = bonusAmount;
        this.bonusEligible = bonusEligible;
    }

    public double getMonthlySalary() {
        return monthlySalary;
    }

    public double getBonusAmount() {
        return bonusAmount;
    }

    public boolean isBonusEligible() {
        return bonusEligible;
    }

    public double calculateMonthlyPay() {
        if (bonusEligible) {
            return monthlySalary + bonusAmount;
        }
        return monthlySalary;
    }
}
