
abstract class SupportHandler{
    protected SupportHandler nextHandler;

    public void setNextHandler(SupportHandler handler){//The client will decide the sequence
        this.nextHandler = handler;
    }

    public abstract void handleRequest(String requestType);
}

class GeneralHandler extends SupportHandler{

    @Override
    public void handleRequest(String requestType){
        if(requestType.equals("general")){
            System.out.println("General Support: handling general inquries");
        }
        else{
            if(nextHandler != null) nextHandler.handleRequest(requestType);
        }
    }
}


class BillingHandler extends SupportHandler{

    @Override
    public void handleRequest(String requestType){
        if(requestType.equals("refund")){
            System.out.println("Billing Support: handling refund inquries");
        }
        else{
            if(nextHandler != null) nextHandler.handleRequest(requestType);
        }
    }
}


class TechnicalHandler extends SupportHandler{

    @Override
    public void handleRequest(String requestType){
        if(requestType.equals("technical")){
            System.out.println("Technical Support: handling technical inquries");
        }
        else{
            if(nextHandler != null) nextHandler.handleRequest(requestType);
        }
    }
}

class DeliveryHandler extends SupportHandler{

    @Override
    public void handleRequest(String requestType){
        if(requestType.equals("delivery")){
            System.out.println("Delivery Support: handling technical inquries");
        }
        else{
            if(nextHandler != null) nextHandler.handleRequest(requestType);
            else System.out.println("No handler for this request");
        }
    }
}


/*class CustomerSupportService{
    //Violates OCP, SRP, and difficult to rearrange the sequence
    public void handleRequest(String requestType){
        if(requestType.equals("general")){
            System.out.println("Handled by General team");
        }
        else if(requestType.equals("refund")){
            System.out.println("Handled by Billing team");
        }
        else if(requestType.equals("technical")){
            System.out.println("Handled by Technical team");
        }
        else if(requestType.equals("delivery")){
            System.out.println("Handled by Delivery team");
        }
        else{
            //throw new InvalidTypeException("Invalid request type");
            System.out.println("Invalid request");
        }
    }
}*/

class Main{
    public static void main(String[] args){
        /*CustomerSupportService supportService = new CustomerSupportService();

        supportService.handleRequest("general");
        supportService.handleRequest("refund");*/

        SupportHandler generalHandler = new GeneralHandler();
        SupportHandler billingHandler = new BillingHandler();
        SupportHandler technicalHandler = new TechnicalHandler();
        SupportHandler deliveryHandler = new DeliveryHandler();

        //general -> refund -> technical -> delivery
        generalHandler.setNextHandler(billingHandler);
        billingHandler.setNextHandler(technicalHandler);
        technicalHandler.setNextHandler(deliveryHandler);

        generalHandler.handleRequest("delivery");
        billingHandler.handleRequest("technical");
    }
}

/*
Chain of Responsibilities
1) Behavioral Desing Pattern
2) Transforms a particular behaviors into a stand-alone objects called Handlers
3) Request passes along a chain of Handlers
4) Each Handler can decide either to process the request or pass it to next Handler
5) Decouples sender of a request from the receivers.
6) The client will decide the sequence.

*/