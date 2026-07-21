
//     public double calculateTax(String region, double amount){
//         if(region.equalsIgnoreCase("India")) return amount + 0.18*amount;
//         else if(region.equalsIgnoreCase("US")) return amount + 0.08*amount;
//         else if(region.equalsIgnoreCase("UK")) return amount + 0.12*amount;
//         else return amount;
//     }
// }


interface TaxCalculator {
    double calculateTax(double amount);
}


class IndiaTaxCalculator implements TaxCalculator {

    public double calculateTax(double amount) {
        return amount * 0.18;
    }
}

class USATaxCalculator implements TaxCalculator {

    public double calculateTax(double amount) {
        return amount * 0.08;
    }
}

class GermanyTaxCalculator implements TaxCalculator {
    public double calculateTax(double amount) {
        return amount * 0.02;
    }
}

class Invoice {
    private TaxCalculator taxCalculator;
    private double amount;

    public Invoice(double amount, TaxCalculator taxCalculator){
        this.amount = amount;
        this.taxCalculator = taxCalculator;
    }

    public double getTotalAmount(){
        return amount + taxCalculator.calculateTax(amount);
    }
}


class Main {
    public static void main(String[] args) {
        double amount = 1000.0;

        Invoice indiaInvoice = new Invoice(amount, new IndiaTaxCalculator());
        System.out.println("Total (India): ₹" + indiaInvoice.getTotalAmount());

        Invoice usInvoice = new Invoice(amount, new USATaxCalculator());
        System.out.println("Total (US): $" + usInvoice.getTotalAmount());

        //new
        Invoice germanyInvoice = new Invoice(amount, new GermanyTaxCalculator());
        System.out.println("Total (Germany): $" + germanyInvoice.getTotalAmount());
        
    }
}
