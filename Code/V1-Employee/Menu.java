import java.util.Scanner;

public class Menu {

    private EmployeeManager manager;
    private Scanner scanner = new Scanner(System.in);

    public Menu(EmployeeManager manager) {
        this.manager = manager;
    }

    public void start() {
        String choice = "";
        while (!choice.equals("0")) {
            System.out.println();
            System.out.println("1 Add  2 Show all  3 Search id  4 Search name  5 Remove  6 Payroll  0 Exit");
            choice = readText("Choice");
            try {
                switch (choice) {
                    case "1": addEmployee(); break;
                    case "2": showAll(); break;
                    case "3": print(manager.findById(readInt("id"))); break;
                    case "4": searchByName(); break;
                    case "5": removeEmployee(); break;
                    case "6": showPayroll(); break;
                    case "0": break;
                    default: System.out.println("Error: unknown choice");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: please enter a valid number");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void addEmployee() {
        String category = readText("Category (1 = full-time, 2 = part-time, 3 = intern)");
        int id = readInt("id");
        String name = readText("name");
        if (category.equals("1")) {
            double salary = readDouble("monthlySalary");
            double bonus = readDouble("bonusAmount");
            boolean eligible = readText("bonusEligible (yes/no)").equalsIgnoreCase("yes");
            manager.addFullTimeEmployee(new FullTimeEmployee(id, name, salary, bonus, eligible));
        } else if (category.equals("2")) {
            double rate = readDouble("hourlyRate");
            int hours = readInt("hoursWorked");
            manager.addPartTimeEmployee(new PartTimeEmployee(id, name, rate, hours));
        } else if (category.equals("3")) {
            double pay = readDouble("fixedMonthlyPay");
            int maxHours = readInt("maxHours");
            int hours = readInt("hoursWorked");
            manager.addIntern(new Intern(id, name, pay, maxHours, hours));
        } else {
            throw new IllegalArgumentException("category must be 1, 2 or 3");
        }
    }

    private void showAll() {
        System.out.println("Full-time:");
        for (FullTimeEmployee e : manager.getFullTimeEmployees()) {
            System.out.println("  " + e.getId() + " " + e.getName());
        }
        System.out.println("Part-time:");
        for (PartTimeEmployee e : manager.getPartTimeEmployees()) {
            System.out.println("  " + e.getId() + " " + e.getName());
        }
        System.out.println("Interns:");
        for (Intern e : manager.getInterns()) {
            System.out.println("  " + e.getId() + " " + e.getName());
        }
    }

    private void searchByName() {
        for (Employee e : manager.findByName(readText("name"))) {
            print(e);
        }
    }

    private void removeEmployee() {
        if (!manager.removeEmployee(readInt("id"))) {
            System.out.println("Not found");
        }
    }

    private void showPayroll() {
        for (FullTimeEmployee e : manager.getFullTimeEmployees()) {
            System.out.println(e.getName() + ": " + e.calculateMonthlyPay());
        }
        for (PartTimeEmployee e : manager.getPartTimeEmployees()) {
            System.out.println(e.getName() + ": " + e.calculateMonthlyPay());
        }
        for (Intern e : manager.getInterns()) {
            System.out.println(e.getName() + ": " + e.calculateMonthlyPay());
        }
    }

    private void print(Employee employee) {
        if (employee == null) {
            System.out.println("Not found");
        } else {
            System.out.println(employee.getId() + " " + employee.getName());
        }
    }

    private String readText(String label) {
        System.out.print(label + ": ");
        return scanner.nextLine().trim();
    }

    private int readInt(String label) {
        return Integer.parseInt(readText(label));
    }

    private double readDouble(String label) {
        return Double.parseDouble(readText(label));
    }
}
