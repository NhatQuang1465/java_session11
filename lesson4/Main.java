package lesson4;

public class Main {
    public static void main(String[] args) {

        Employee[] employees = {new FullTimeEmployee(1, "Quang", 15000000),
                new PartTimeEmployee(2, "An", 120, 50000),
                new FullTimeEmployee(3, "Minh", 18000000)
        };
        for (Employee emp : employees) {
            emp.showInfo();
            System.out.println("Salary: " + emp.calculateSalary());
            if (emp instanceof BonusEligible) {
                BonusEligible bonus = (BonusEligible) emp;
                System.out.println("Bonus: " + bonus.calculateBonus());
            } else {
                System.out.println("Khong co thuong");
            }
            System.out.println("--------------------");
        }
    }
}