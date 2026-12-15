import java.util.ArrayList;

public class EmployeeManager {

    private ArrayList<FullTimeEmployee> fullTimeEmployees = new ArrayList<>();
    private ArrayList<PartTimeEmployee> partTimeEmployees = new ArrayList<>();
    private ArrayList<Intern> interns = new ArrayList<>();

    public void addFullTimeEmployee(FullTimeEmployee employee) {
        checkIdIsFree(employee.getId());
        fullTimeEmployees.add(employee);
    }

    public void addPartTimeEmployee(PartTimeEmployee employee) {
        checkIdIsFree(employee.getId());
        partTimeEmployees.add(employee);
    }

    public void addIntern(Intern intern) {
        checkIdIsFree(intern.getId());
        interns.add(intern);
    }

    public ArrayList<FullTimeEmployee> getFullTimeEmployees() {
        return fullTimeEmployees;
    }

    public ArrayList<PartTimeEmployee> getPartTimeEmployees() {
        return partTimeEmployees;
    }

    public ArrayList<Intern> getInterns() {
        return interns;
    }

    public Employee findById(int id) {
        for (FullTimeEmployee employee : fullTimeEmployees) {
            if (employee.getId() == id) {
                return employee;
            }
        }
        for (PartTimeEmployee employee : partTimeEmployees) {
            if (employee.getId() == id) {
                return employee;
            }
        }
        for (Intern intern : interns) {
            if (intern.getId() == id) {
                return intern;
            }
        }
        return null;
    }

    public ArrayList<Employee> findByName(String name) {
        ArrayList<Employee> result = new ArrayList<>();
        for (FullTimeEmployee employee : fullTimeEmployees) {
            if (employee.getName().equalsIgnoreCase(name)) {
                result.add(employee);
            }
        }
        for (PartTimeEmployee employee : partTimeEmployees) {
            if (employee.getName().equalsIgnoreCase(name)) {
                result.add(employee);
            }
        }
        for (Intern intern : interns) {
            if (intern.getName().equalsIgnoreCase(name)) {
                result.add(intern);
            }
        }
        return result;
    }

    public boolean removeEmployee(int id) {
        for (int i = 0; i < fullTimeEmployees.size(); i++) {
            if (fullTimeEmployees.get(i).getId() == id) {
                fullTimeEmployees.remove(i);
                return true;
            }
        }
        for (int i = 0; i < partTimeEmployees.size(); i++) {
            if (partTimeEmployees.get(i).getId() == id) {
                partTimeEmployees.remove(i);
                return true;
            }
        }
        for (int i = 0; i < interns.size(); i++) {
            if (interns.get(i).getId() == id) {
                interns.remove(i);
                return true;
            }
        }
        return false;
    }

    private void checkIdIsFree(int id) {
        if (findById(id) != null) {
            throw new IllegalArgumentException("id " + id + " is already used");
        }
    }
}
