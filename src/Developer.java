public class Developer extends Employee{

    private String primaryProgrammingLanguage;

    public Developer(String name, int nationalID, double salary, String primaryProgrammingLanguage) {
        super(name, nationalID, salary);
        this.primaryProgrammingLanguage = primaryProgrammingLanguage;
    }

    public void setPrimaryProgrammingLanguage(String primaryProgrammingLanguage) {
        this.primaryProgrammingLanguage = primaryProgrammingLanguage;
    }

    public String getPrimaryProgrammingLanguage() {
        return primaryProgrammingLanguage;
    }
    
}
