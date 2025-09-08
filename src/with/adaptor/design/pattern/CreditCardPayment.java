package with.adaptor.design.pattern;

public class CreditCardPayment implements PaymentStrategy {
    @Override
    public void makePayment(double amount) {
        System.out.println("Payment using credit card: " + amount);
    }
}
