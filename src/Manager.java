import java.util.ArrayList;

public class Manager extends Employee {

    private final double managementBounds;
    private ArrayList<Employee> teamMembers;

    public Manager(String name, int nationalID, double salary, double managementBounds) {
        super(name, nationalID, salary);
        this.managementBounds = managementBounds;
    }

    public void setTeamMembers(String name, int nationalID, double salary) {
        teamMembers.add(new Employee(name, nationalID, salary));
    }

    public double getManagementBounds() {
        return managementBounds;
    }

    public ArrayList<Employee> getTeamMembers() {
        return teamMembers;
    }

    
}
