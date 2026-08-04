
interface PaymentGateway{
    void processPayment(double amount);
}

//India
class RazorpayGateway implements PaymentGateway{

    public void processPayment(double amount){
        System.out.println("India Amount : "+amount+ " processing using Razorpay");
    }

}

class PayUGateway implements PaymentGateway{

    public void processPayment(double amount){
        System.out.println("India Amount : "+amount+ " processing using PayUGateway");
    }
    
}

//USA
class StripeGateway implements PaymentGateway{

    public void processPayment(double amount){
        System.out.println("USA Amount : "+amount+ " processing using StripeGateway");
    }

}

class PayPalGateway implements PaymentGateway{

    public void processPayment(double amount){
        System.out.println("USA Amount : "+amount+ " processing using PayPalGateway");
    }
    
}

/*interface RegionPaymentGatewayFactory{
    PaymentGateway getPaymentGateway(String gatewayType);
}

class IndiaPaymentGatewayFactory implements RegionPaymentGatewayFactory{

    public PaymentGateway getPaymentGateway(String gatewayType){
       
        if(gatewayType.equalsIgnoreCase("Razorpay")){
            return new RazorpayGateway();
        }
        else if(gatewayType.equalsIgnoreCase("PayU")){
            return new PayUGateway();
        }
        else throw new IllegalArgumentException("Invalid gateway : "+gatewayType);
    }
}

class USAPaymentGatewayFactory implements RegionPaymentGatewayFactory{

    public PaymentGateway getPaymentGateway(String gatewayType){
       
        if(gatewayType.equalsIgnoreCase("PayPal")){
            return new PayPalGateway();
        }
        else if(gatewayType.equalsIgnoreCase("Stripe")){
            return new StripeGateway();
        }
        else throw new IllegalArgumentException("Invalid gateway : "+gatewayType);
    }
}*/


interface Invoice{
    void generateInvoice(double amount);
}

//India
class GST1Invoice implements Invoice{
    public void generateInvoice(double amount){
        System.out.println("Generated India GST1 Invoice for amount : "+amount);
    }
}

class GST2Invoice implements Invoice{
    public void generateInvoice(double amount){
        System.out.println("Generated India GST2 Invoice for amount : "+amount);
    }
}


//USA
class US1Invoice implements Invoice{
    public void generateInvoice(double amount){
        System.out.println("Generated USA US1 Invoice for amount : "+amount);
    }
}

class US2Invoice implements Invoice{
    public void generateInvoice(double amount){
        System.out.println("Generated USA US2 Invoice for amount : "+amount);
    }
}

/*interface InvoiceFactory {
    Invoice getInvoice(String type);
}

class IndiaInvoiceFactory implements InvoiceFactory{
    public Invoice getInvoice(String type){
        if(type.equalsIgnoreCase("type-1")){
            return new GST1Invoice();
        }
        else if(type.equalsIgnoreCase("type-2")){
            return new GST2Invoice();
        }
        else throw new IllegalArgumentException("Invalid Invoice type : "+type);
    }
}

class USAInvoiceFactory implements InvoiceFactory{
    public Invoice getInvoice(String type){
        if(type.equalsIgnoreCase("UStype-1")){
            return new US1Invoice();
        }
        else if(type.equalsIgnoreCase("UStype-2")){
            return new US2Invoice();
        }
        else throw new IllegalArgumentException("Invalid Invoice type : "+type);
    }
}*/


// class InvoiceFactory{
//     public static Invoice getInvoice(String type){
//         if(type.equalsIgnoreCase("type-1")){
//             return new GST1Invoice();
//         }
//         else if(type.equalsIgnoreCase("type-2")){
//             return new GST2Invoice();
//         }
//         else throw new IllegalArgumentException("Invalid Invoice type : "+type);
//     }
// }


// class CheckoutService{
//     private PaymentGateway paymentGateway;
//     private Invoice invoice;
//     private String gatewayType;
//     private String invoiceType;

//     public CheckoutService(String gatewayType, String invoiceType){
//         paymentGateway = PaymentGatewayFactory.getPaymentGateway(gatewayType);
//         invoice = InvoiceFactory.getInvoice(invoiceType);
//     }

//     public void process(double amount){
//         paymentGateway.processPayment(amount);
//         invoice.generateInvoice(amount);
//     }

// }

// class CheckoutService{
//     private PaymentGateway paymentGateway;
//     private Invoice invoice;
//     private String gatewayType;
//     private String invoiceType;

//     public CheckoutService(RegionPaymentGatewayFactory factory, InvoiceFactory invoiceFactory, String gatewayType, String invoiceType){
        
//         paymentGateway = factory.getPaymentGateway(gatewayType);
//         invoice = invoiceFactory.getInvoice(invoiceType);
//     }

//     public void process(double amount){
//         paymentGateway.processPayment(amount);
//         invoice.generateInvoice(amount);
//     }

// }

//since both factories are related, we can create a single interface which contains a group of multiple factories responsible for creating group of related objects

interface RegionFactory{
    PaymentGateway getPaymentGateway(String gatewayType);
    Invoice getInvoice(String type);
}

class IndiaFactory implements RegionFactory{

    @Override
    public PaymentGateway getPaymentGateway(String gatewayType){
       
        if(gatewayType.equalsIgnoreCase("Razorpay")){
            return new RazorpayGateway();
        }
        else if(gatewayType.equalsIgnoreCase("PayU")){
            return new PayUGateway();
        }
        else throw new IllegalArgumentException("Invalid gateway : "+gatewayType);
    }

    @Override
    public Invoice getInvoice(String type){
        if(type.equalsIgnoreCase("type-1")){
            return new GST1Invoice();
        }
        else if(type.equalsIgnoreCase("type-2")){
            return new GST2Invoice();
        }
        else throw new IllegalArgumentException("Invalid Invoice type : "+type);
    }
}

class USAFactory implements RegionFactory{

    @Override
    public PaymentGateway getPaymentGateway(String gatewayType){
       
        if(gatewayType.equalsIgnoreCase("PayPal")){
            return new PayPalGateway();
        }
        else if(gatewayType.equalsIgnoreCase("Stripe")){
            return new StripeGateway();
        }
        else throw new IllegalArgumentException("Invalid gateway : "+gatewayType);
    }

    @Override
    public Invoice getInvoice(String type){
        if(type.equalsIgnoreCase("UStype-1")){
            return new US1Invoice();
        }
        else if(type.equalsIgnoreCase("UStype-2")){
            return new US2Invoice();
        }
        else throw new IllegalArgumentException("Invalid Invoice type : "+type);
    }
}

class CheckoutService{
    private PaymentGateway paymentGateway;
    private Invoice invoice;
    private String gatewayType;
    private String invoiceType;

    public CheckoutService(RegionFactory factory, String gatewayType, String invoiceType){
        
        paymentGateway = factory.getPaymentGateway(gatewayType);
        invoice = factory.getInvoice(invoiceType);
    }

    public void process(double amount){
        paymentGateway.processPayment(amount);
        invoice.generateInvoice(amount);
    }

}

class Main{
    public static void main(String[] args) {
        // PaymentGateway paymentGateway = PaymentGatewayFactory.getPaymentGateway("Razorpay");
        // paymentGateway.processPayment(100);     

        // Invoice invoice = InvoiceFactory.getInvoice("type-1");
        // invoice.generateInvoice(100);

        // PaymentGateway paymentGateway2 = PaymentGatewayFactory.getPaymentGateway("PayU");
        // paymentGateway2.processPayment(200); 

        // Invoice invoice2 = InvoiceFactory.getInvoice("type-2");
        // invoice.generateInvoice(200);

        CheckoutService checkoutService = new CheckoutService(new IndiaFactory(), "Razorpay", "type-1");
        checkoutService.process(100);

        CheckoutService checkoutService2 = new CheckoutService(new USAFactory(), "PayPal", "UStype-2");
        checkoutService2.process(200);
    }
}