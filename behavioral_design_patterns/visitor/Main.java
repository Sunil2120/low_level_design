
import java.util.*;


/*// Class representing a Physical Product
class PhysicalProduct {
    // Method to print invoice for physical product
    void printInvoice() {
        System.out.println("Printing invoice for Physical Product...");
    }

    // Method to calculate shipping cost for physical product
    double calculateShippingCost() {
        System.out.println("Calculating shipping cost for Physical Product...");
        return 10.0; // Example shipping cost
    }
}

// Class representing a Digital Product
class DigitalProduct {
    // Method to print invoice for digital product
    void printInvoice() {
        System.out.println("Printing invoice for Digital Product...");
    }

    // No shipping cost for digital product
}

// Class representing a Gift Card Product
class GiftCard {
    // Method to print invoice for gift card
    void printInvoice() {
        System.out.println("Printing invoice for Gift Card...");
    }

    // Method to calculate discount for gift card
    double calculateDiscount() {
        System.out.println("Calculating discount for Gift Card...");
        return 5.0; // Example discount
    }
}

class Main {
    public static void main(String[] args) {

        //Violates SRP, OCP
        // Create instances of different products
        List<Object> cart = Arrays.asList(new PhysicalProduct(), new DigitalProduct(), new GiftCard());

        // Loop through cart and perform actions based on product type
        for (Object item : cart) {
            if (item instanceof PhysicalProduct) {
                PhysicalProduct physicalProduct = (PhysicalProduct) item;
                physicalProduct.printInvoice();
                double shippingCost = physicalProduct.calculateShippingCost();
                System.out.println("Shipping cost: " + shippingCost + "\n");
            } 
            else if (item instanceof DigitalProduct) {
                DigitalProduct digitalProduct = (DigitalProduct) item;
                digitalProduct.printInvoice();
                System.out.println("No shipping cost for Digital Product." + "\n");
            } 
            else if (item instanceof GiftCard) {
                GiftCard giftCard = (GiftCard) item;
                giftCard.printInvoice();
                double discount = giftCard.calculateDiscount();
                System.out.println("Discount applied: " + discount + "\n");
            }
        }
    }
}*/


//Element
interface Item{
    void accept(ItemVisitor visitor);
}

class PhysicalProduct implements Item{
    public String name;
    public double weight;

    public PhysicalProduct(String name, double weight){
        this.name = name;
        this.weight = weight;
    }

    @Override
    public void accept(ItemVisitor visitor){
        visitor.visit(this);
    }
}

class DigitalProduct implements Item{
    public String name;
    public int downloadSizeInMb;

    public DigitalProduct(String name, int size){
        this.name = name;
        this.downloadSizeInMb = size;
    }

    @Override
    public void accept(ItemVisitor visitor){
        visitor.visit(this);
    }
}


class DeliveryProduct implements Item{
    public String name;
    public String location;

    public DeliveryProduct(String name, String location){
        this.name = name;
        this.location = location;
    }

    @Override
    public void accept(ItemVisitor visitor){
        visitor.visit(this);
    }
}


//Visitor
interface ItemVisitor{
    public void visit(PhysicalProduct item);
    public void visit(DigitalProduct item);
    public void visit(DeliveryProduct item);
}

// ============ Concrete Visitors ==============
class InvoiceVisitor implements ItemVisitor {

    @Override
    public void visit(PhysicalProduct item) {
        System.out.println("Invoice: " + item.name + " - Shipping to customer");
    }


    @Override
    public void visit(DigitalProduct item) {
        System.out.println("Invoice: " + item.name + " - Email with download link");
    }

    @Override
    public void visit(DeliveryProduct item) {
        System.out.println("Invoice: Delivery Product location: " + item.location);
    }
}


// ============ Concrete Visitors ==============
class ShippingCostVisitor implements ItemVisitor {
    public void visit(PhysicalProduct item) {
        System.out.println("Shipping cost for " + item.name + ": Rs. " + (item.weight * 10));
    }

    public void visit(DigitalProduct item) {
        System.out.println(item.name + " is digital -- No shipping cost.");
    }

    public void visit(DeliveryProduct item) {
        System.out.println("delivery via location -- No shipping cost.");
    }
}




class Main{
    public static void main(String[] args){
        List<Item> items = new ArrayList<>();
        items.add(new PhysicalProduct("Stand", 100));
        items.add(new DigitalProduct("Game Pass", 350));
        items.add(new DeliveryProduct("Laptop", "Bangalore"));
        items.add(new PhysicalProduct("Mouse", 100));

        InvoiceVisitor invoiceVisitor = new InvoiceVisitor();
        ShippingCostVisitor shippingCostVisitor = new ShippingCostVisitor();

        for(Item item : items){
            item.accept(invoiceVisitor);
            item.accept(shippingCostVisitor);
        }


    }
}
/*
Visitor Pattern
1) Behavioral Design Pattern
2) Adds new operations to existing classes without modifying the classes themselves.
3) Moves the logic to a separate class called Visitor.
4) Element classes: classes on which operations are performed.
5) Element classes: implements accept method
6) Visitor classes : which implements the operations -> implements visit method for each type of Element class.
*/