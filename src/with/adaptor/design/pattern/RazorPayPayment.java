package with.adaptor.design.pattern;

public class RazorPayPayment {

    /*
    * Incompatible with PaymentStrategy
    * */
    public void pay(double amount) {
        System.out.println("Payment using RazorPay: " + amount);
    }
}
