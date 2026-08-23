


class OrderContext{
    private OrderState currentState;
    
    public OrderContext(){
        this.currentState = new OrderPlacedState();
    }

    public void setState(OrderState orderState){
        this.currentState = orderState;
    }

    public void next(){
        this.currentState.next(this);
    }

    public void cancel(){
        this.currentState.cancel(this);
    }

    public String getCurrentState(){
        return this.currentState.getStateName();
    }
}


interface OrderState{
    String getStateName();
    void next(OrderContext orderContext);
    void cancel(OrderContext orderContext);
}

class OrderPlacedState implements OrderState {

    @Override
    public void next(OrderContext context) {
        context.setState(new PreparingState());
        System.out.println("Order is now being prepared.");
    }

    @Override
    public void cancel(OrderContext context) {
        context.setState(new CancelledState());
        System.out.println("Order has been cancelled.");
    }

    @Override
    public String getStateName() {
        return "ORDER_PLACED";
    }
}

// PreparingState handles the behavior when the order is being prepared
class PreparingState implements OrderState {
    
    @Override
    public void next(OrderContext context) {
        context.setState(new OutForDeliveryState());
        System.out.println("Order is out for delivery.");
    }

    @Override
    public void cancel(OrderContext context) {
        context.setState(new CancelledState());
        System.out.println("Order has been cancelled.");
    }

    @Override
    public String getStateName() {
        return "PREPARING";
    }
}

// OutForDeliveryState handles the behavior when the order is out for delivery
class OutForDeliveryState implements OrderState {
    
    @Override
    public void next(OrderContext context) {
        context.setState(new DeliveredState());
        System.out.println("Order has been delivered.");
    }

    @Override
    public void cancel(OrderContext context) {
        System.out.println("Cannot cancel. Order is out for delivery.");
    }

    @Override
    public String getStateName() {
        return "OUT_FOR_DELIVERY";
    }
}

// DeliveredState handles the behavior when the order is delivered
class DeliveredState implements OrderState {
    @Override
    public void next(OrderContext context) {
        System.out.println("Order is already delivered.");
    }

    @Override
    public void cancel(OrderContext context) {
        System.out.println("Cannot cancel a delivered order.");
    }

    @Override
    public String getStateName() {
        return "DELIVERED";
    }
}

// CancelledState handles the behavior when the order is cancelled
class CancelledState implements OrderState {
    @Override
    public void next(OrderContext context) {
        System.out.println("Cancelled order cannot move to next state.");
    }

    @Override
    public void cancel(OrderContext context) {
        System.out.println("Order is already cancelled.");
    }

    @Override
    public String getStateName() {
        return "CANCELLED";
    }
}




//Violates SRP and OCP
//more if-else and switch statements
//no proper state and state-transition management
/*class Order{
    private String currentState;

    public Order(){
        this.currentState = "ORDER_PLACED";
    }

    public String getCurrentState(){
        return this.currentState;
    }

    public void nextState(){
        switch(this.currentState){
            case "ORDER_PLACED" : currentState = "ORDER_PREPARING" ; break;
            case "ORDER_PREPARING" : currentState = "OUT_FOR_DELIVERY" ; break;
            case "OUT_FOR_DELIVERY" : currentState = "DELIVERED" ; break;
            default : System.out.println("Invalid State"); break;
        }
    }

    public void cancel(){
        if(currentState.equals("ORDER_PLACED") || currentState.equals("ORDER_PREPARING")){
            System.out.println("Order has been cancelled");
            this.currentState = "CANCELLED";
        }
        else{
            System.out.println("Order can't be cancelled now");
        }
    }
}*/

class Main{
    public static void main(String[] args) {
        OrderContext order = new OrderContext();
        System.out.println(order.getCurrentState());

        order.next();
        System.out.println(order.getCurrentState());
        order.next();
        System.out.println(order.getCurrentState());
        order.next();
        System.out.println(order.getCurrentState());
        order.cancel();
        System.out.println(order.getCurrentState());
        System.out.println(order.getCurrentState());
    }
}

/*
State Pattern - object's behavior depends on it's current internal state
1) Each State has it's own separate Standalone class.
2) State Pattern helps in transition between these states.
*/

