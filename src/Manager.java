import java.util.ArrayList;

public class Manager extends Employee {

    private final double managementBounds;
    private ArrayList<Employee> teamMembers;
    private double budget;

    public Manager(String name, int nationalID, double salary, double managementBounds, double budget) {
        super(name, nationalID, salary);
        this.managementBounds = managementBounds;
        this.budget = budget;
    }

    public void setTeamMembers(String name, int nationalID, double salary) {
        teamMembers.add(new Employee(name, nationalID, salary));
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public double getManagementBounds() {
        return managementBounds;
    }

    public ArrayList<Employee> getTeamMembers() {
        return teamMembers;
    }

    public double getBudget() {
        return budget;
    }

    @Override
    public double getSalary() {
        return super.getSalary() + managementBounds + (budget * 20) / 100;
    }

    @Override
    public String toString() {
        return super.toString() + ", Team Members = " + getTeamMembers();
    }
}
