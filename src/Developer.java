public class Developer extends Employee{

    private String primaryProgrammingLanguage;
    private double codingBounds;

    public Developer(String name, int nationalID, double salary, String primaryProgrammingLanguage) {
        super(name, nationalID, salary);
        this.primaryProgrammingLanguage = primaryProgrammingLanguage;
    }

    public void setPrimaryProgrammingLanguage(String primaryProgrammingLanguage) {
        this.primaryProgrammingLanguage = primaryProgrammingLanguage;
    }

    public void setCodingBounds(double codingBounds) {
        this.codingBounds = codingBounds;
    }

    public String getPrimaryProgrammingLanguage() {
        return primaryProgrammingLanguage;
    }

    @Override
    public double getSalary() {
        return super.getSalary() +  codingBounds;
    }

    @Override
    public String toString() {
        return super.toString() + "[primary programmig language = " + primaryProgrammingLanguage + "]";
    }
}
