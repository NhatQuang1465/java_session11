package lesson2;

public class Main {
    public static void main(String[] args) {

        Payment[] payments = {
                new CashPayment(100000),
                new CreditCardPayment(200000),
                new EWalletPayment(300000)
        };

        for (Payment payment : payments) {

            payment.printAmount();
            payment.pay();

            if (payment instanceof Refundable) {
                ((Refundable) payment).refund();
            }

            System.out.println("------------------");
        }
    }
}
