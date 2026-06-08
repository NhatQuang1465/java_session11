package lesson3;

public class Main {
    public static void main(String[] args) {

        Employee[] employees = {
                new FullTimeEmployee(1, "Nguyen Van A", 15000000),
                new PartTimeEmployee(2, "Tran Thi B", 80, 50000),
                new FullTimeEmployee(3, "Le Van C", 12000000),
                new PartTimeEmployee(4, "Pham Thi D", 60, 45000)
        };

        for (Employee emp : employees) {

            emp.showInfo();

            System.out.println("Lương: " + emp.calculateSalary());

            if (emp instanceof BonusEligible) {
                BonusEligible bonusEmp = (BonusEligible) emp;

                System.out.println(
                        "Thưởng: " + bonusEmp.calculateBonus()
                );
            } else {
                System.out.println("Không có thưởng");
            }

            System.out.println("----------------------");
        }
    }
}