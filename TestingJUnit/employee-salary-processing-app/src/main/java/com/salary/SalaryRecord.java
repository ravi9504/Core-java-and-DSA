package TestingJUnit.employee-salary-processing-app.src.main.java.com.salary;

public class SalaryRecord {

    private Employee employee;
    private double bonus;
    private double totalSalary;

    public SalaryRecord(Employee employee, double bonus,
                        double totalSalary) {
        this.employee = employee;
        this.bonus = bonus;
        this.totalSalary = totalSalary;
    }

    public Employee getEmployee() {
        return employee;
    }

    public double getBonus() {
        return bonus;
    }

    public double getTotalSalary() {
        return totalSalary;
    }
}