public class Employee {

    private int id;
    private String name;

    public Employee(int id, String name) {
        if (id <= 0) {
            throw new IllegalArgumentException("id must be positive, but was " + id);
        }
        this.id = id;
        setName(name);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name must not be empty");
        }
        this.name = name;
    }
}
