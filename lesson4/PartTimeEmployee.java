package lesson4;

public class PartTimeEmployee extends Employee {

    private int workingHours;
    private double hourlyRate;

    public PartTimeEmployee(int id,
                            String name,
                            int workingHours,
                            double hourlyRate) {

        super(id, name);
        this.workingHours = workingHours;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {
        return workingHours * hourlyRate;
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Working Hours: " + workingHours);
        System.out.println("Hourly Rate: " + hourlyRate);
    }
}