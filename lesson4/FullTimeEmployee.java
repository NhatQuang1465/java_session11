package lesson4;

public class FullTimeEmployee extends Employee implements BonusEligible {

    private double baseSalary;

    public FullTimeEmployee(int id,
                            String name,
                            double baseSalary) {
        super(id, name);
        this.baseSalary = baseSalary;
    }

    @Override
    public double calculateSalary() {
        return baseSalary;
    }

    @Override
    public double calculateBonus() {
        return baseSalary * 0.1;
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Base Salary: " + baseSalary);
    }
}