import java.util.ArrayList;

public class Company {

    private ArrayList<Employee> employeesList = new ArrayList<>();

    public void addEmployee(Employee employee) {
        employeesList.add(employee);
    }

    public void printPayroll() {
        for (Employee employee : employeesList) {
            System.out.println(employee);
        }
    }

    public void findEmployee(int id) {
        for(Employee employee : employeesList) {
            if (employee.getNationalID() == id) System.out.println(employee);
        }
    }
}
