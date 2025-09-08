package with.adaptor.design.pattern;

public class OrderService {

    private final PaymentStrategy paymentStrategy;

    public OrderService(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void checkout(double amount) {
        paymentStrategy.makePayment(amount);
    }

    /*
    * Would require rewriting your code to support every new payment gateway.
    * */
}
