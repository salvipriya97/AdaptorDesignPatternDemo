package with.adaptor.design.pattern;

public class RazorPayAdaptor implements PaymentStrategy{

    private final RazorPayPayment razorPayPayment;

    public RazorPayAdaptor(RazorPayPayment razorPayPayment) {
        this.razorPayPayment = razorPayPayment;
    }

    @Override
    public void makePayment(double amount) {
        razorPayPayment.pay(amount);
    }
}
