import java.util.*;

interface PaymentGateway{
    void pay(String orderId, double amount);
}


class PayU implements PaymentGateway{

    @Override
    public void pay(String orderId, double amount){
        System.out.println("Paid Rs: "+amount+" using PayU for order : "+orderId);
    }
}

//Adapee
class RazorPayAPI {
    public void makePayment(double amount, String invoiceId){
        System.out.println("Paid Rs: "+amount+" using RazorPay for Invoice : "+invoiceId);
    }
}

//Adapter
class RazorPayAdapter implements PaymentGateway{
    private RazorPayAPI razorPayAPI;

    public RazorPayAdapter(){
        razorPayAPI = new RazorPayAPI();
    }

    @Override
    public void pay(String orderId, double amount){//converting incompatible method to compatible method
        razorPayAPI.makePayment(amount, orderId);
    }
}


class CheckoutService {

    private PaymentGateway paymentGateway;

    public CheckoutService(PaymentGateway paymentGateway){
        this.paymentGateway = paymentGateway;
    }

    public void checkout(String orderId, double amount){
        this.paymentGateway.pay(orderId, amount);
    }
}

class Main{
    public static void main(String[] args){
        CheckoutService checkoutService = new CheckoutService(new PayU());
        checkoutService.checkout("order-1", 200);

        CheckoutService checkoutServiceRazorpay = new CheckoutService(new RazorPayAdapter());
        checkoutServiceRazorpay.checkout("order-2", 250);

    }
}

