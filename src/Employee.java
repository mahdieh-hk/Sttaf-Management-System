import java.util.Objects;

public class Employee {

    private String name;
    private int nationalID;
    private double salary;

    public Employee(String name, int nationalID, double salary) {
        this.name = name;
        this.nationalID = nationalID;
        this.salary = salary;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNationalID(int nationalID) {
        this.nationalID = nationalID;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public int getNationalID() {
        return nationalID;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public boolean equals(Object otherObject) {

        if (this == otherObject) return true;

        if (otherObject == null) return false;

        if (getClass() != otherObject.getClass()) return false;

        Employee other = (Employee) otherObject;
        return nationalID == other.nationalID;
    }

    @Override
    public int hashCode() {
        return Objects.hash(nationalID);
    }

    @Override
    public String toString() {
        return getClass().getName() + "[name = " + name + ", national ID = " + nationalID + ", salary = " + getSalary() + "]";
    }
}