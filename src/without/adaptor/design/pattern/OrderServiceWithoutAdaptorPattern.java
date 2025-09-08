package without.adaptor.design.pattern;

public class OrderServiceWithoutAdaptorPattern {

    private final PaymentStrategyWithoutAdaptorPattern paymentStrategyWithoutAdaptorPattern;

    public OrderServiceWithoutAdaptorPattern(PaymentStrategyWithoutAdaptorPattern paymentStrategyWithoutAdaptorPattern) {
        this.paymentStrategyWithoutAdaptorPattern = paymentStrategyWithoutAdaptorPattern;
    }

    public void checkout(double amount) {
        paymentStrategyWithoutAdaptorPattern.makePayment(amount);
    }

    /*
    * Would require rewriting your code to support every new payment gateway.
    * */
}
