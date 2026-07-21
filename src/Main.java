public class Main {
    public static void main(String[] args) {
        Company company = new Company();

        Employee employee = new Employee("A", 1, 10);
        Developer developer = new Developer("B", 2, 10, "Java");
        Manager manager = new Manager("C", 3, 10, 0.3, 100);
        Employee devE = new Developer("D", 4, 10, "Python");
        Employee manE = new Manager("E", 5, 10, 0.5, 100);

        company.addEmployee(employee);
        company.addEmployee(developer);
        company.addEmployee(manager);
        company.addEmployee(devE);
        company.addEmployee(manE);

        manager.setTeamMembers(developer);
        manager.setTeamMembers(devE);

        company.printPayroll();

        company.findEmployee(4);
    }
}
