package without.adaptor.design.pattern;

public class CreditCardPaymentWithoutAdaptorPattern implements PaymentStrategyWithoutAdaptorPattern{
    @Override
    public void makePayment(double amount) {
        System.out.println("Payment using credit card: " + amount);
    }
}
