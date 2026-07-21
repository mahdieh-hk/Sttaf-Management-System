public class Developer extends Employee{

    private String primaryProgrammingLanguage;
    private double codingBonus;

    public Developer(String name, int nationalID, double salary, String primaryProgrammingLanguage) {
        super(name, nationalID, salary);
        this.primaryProgrammingLanguage = primaryProgrammingLanguage;
    }

    public void setPrimaryProgrammingLanguage(String primaryProgrammingLanguage) {
        this.primaryProgrammingLanguage = primaryProgrammingLanguage;
    }

    public void setCodingBonus(double codingBonus) {
        this.codingBonus = codingBonus;
    }

    public String getPrimaryProgrammingLanguage() {
        return primaryProgrammingLanguage;
    }

    @Override
    public double getSalary() {
        return super.getSalary() + codingBonus;
    }

    @Override
    public String toString() {
        return super.toString() + "[primary programmig language = " + primaryProgrammingLanguage + "]";
    }
}
