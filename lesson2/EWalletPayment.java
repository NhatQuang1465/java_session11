package lesson2;

public class EWalletPayment extends Payment implements Refundable {

    public EWalletPayment(double amount) {
        super(amount);
    }

    @Override
    public void pay() {
        System.out.println("Thanh toán bằng ví điện tử");
    }

    @Override
    public void refund() {
        System.out.println("Hoàn tiền qua ví điện tử");
    }
}