import java.util.*;


interface CartItem{
    double getPrice();
    void display();
}


class Product implements CartItem{
    private String name;
    private double price;

    public Product(String name, double price){
        this.name = name;
        this.price = price;
    }

    @Override
    public double getPrice(){
        return this.price;
    }

    @Override
    public void display(){
        System.out.println("Product : "+name+ " - "+ price);
    }
}


class ProductBundle implements CartItem{
    private String bundleName;
    private List<CartItem> items;

    public ProductBundle(String name){
        this.bundleName = name;
        items = new ArrayList<>();
    }

    public void addProduct(CartItem product){
        items.add(product);
    }

    @Override
    public double getPrice(){
        double price = 0;
        for(CartItem item : items){
            price += item.getPrice();
        }
        return price;
    }

    @Override
    public void display(){
       for(CartItem item : items){
            item.display();
       }
    }
}

class Main{
    public static void main(String[] args){
        /*// Individual Items
        Product book = new Product("Book", 500);
        Product headphones = new Product("Headphones", 1500);
        Product charger = new Product("Charger", 800);
        Product pen = new Product("Pen", 20);
        Product notebook = new Product("Notebook", 60);

        // Bundle: Iphone Combo
        //can't add ProductBundle to ProductBundle
        ProductBundle iphoneCombo = new ProductBundle("iPhone Combo Pack");
        iphoneCombo.addProduct(headphones);
        iphoneCombo.addProduct(charger);
    
        // Bundle: School Kit
        ProductBundle schoolKit = new ProductBundle("School Kit");
        schoolKit.addProduct(pen);
        schoolKit.addProduct(notebook);

        List<Object> cart = new ArrayList<>();
        cart.add(iphoneCombo);
        cart.add(book);
        cart.add(schoolKit);

        //get total price and display

        double totalPrice = 0;

        for(Object item : cart){//client not able to treate Product and ProductBundle the same way
            if(item instanceof Product){
                totalPrice += ((Product)(item)).getPrice();
                ((Product)(item)).display();//redundancy
            }
            else if(item instanceof ProductBundle){
                totalPrice += ((ProductBundle)(item)).getPrice();
                ((ProductBundle)(item)).display();//redundancy
            }
        }

        System.out.println("Total Price : "+ totalPrice);*/


        // Individual Items
        Product book = new Product("Book", 500);
        Product headphones = new Product("Headphones", 1500);
        Product charger = new Product("Charger", 800);
        Product pen = new Product("Pen", 20);
        Product notebook = new Product("Notebook", 60);

        // Bundle: Iphone Combo
        ProductBundle iphoneCombo = new ProductBundle("iPhone Combo Pack");
        iphoneCombo.addProduct(headphones);
        iphoneCombo.addProduct(charger);
    
        // Bundle: School Kit
        ProductBundle schoolKit = new ProductBundle("School Kit");
        schoolKit.addProduct(pen);
        schoolKit.addProduct(notebook);
        schoolKit.addProduct(iphoneCombo);//Adding ProductBundle to a ProductBundle

        List<CartItem> cart = new ArrayList<>();
        cart.add(iphoneCombo);
        cart.add(book);
        cart.add(schoolKit);

        //get total price and display

        double totalPrice = 0;

        for(CartItem item : cart){//client not able to treate Product and ProductBundle the same way
            totalPrice += item.getPrice();
            item.display();
        }

        System.out.println("Total Price : "+ totalPrice);
    }
}