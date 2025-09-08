import with.adaptor.design.pattern.CreditCardPayment;
import with.adaptor.design.pattern.OrderService;
import with.adaptor.design.pattern.RazorPayAdaptor;
import with.adaptor.design.pattern.RazorPayPayment;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        OrderService orderService = new OrderService(new CreditCardPayment());
        orderService.checkout(150);

        OrderService orderService1 = new OrderService(new RazorPayAdaptor(new RazorPayPayment()));
        orderService1.checkout(1000);

        /*
        * You can now plug any third-party API into your existing system without rewriting it.
          Your system still depends only on PaymentProcessor.
          New integrations become easy—just write a new adapter for the new gateway.
        * */
    }
}