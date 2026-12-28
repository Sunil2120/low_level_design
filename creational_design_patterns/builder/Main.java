
import java.util.List;

//increased complexity and everything has to passed at once
// class BurgerMeal{

//     //Required
//     private final String bun;//immutablity so final
//     private final String patty;

//     //Optional
//     private final Boolean hasCheese;
//     private final List<String> toppings;
//     private final String drink;
//     private final String side;

//     public BurgerMeal(String bun, String patty, Boolean hasCheese, List<String> toppings,
//                 String drink, String side){

//             this.bun = bun;
//             this.patty = patty;
//             this.hasCheese = hasCheese;
//             this.toppings = toppings;
//             this.drink = drink;
//             this.side = side;
//     }

// }

//Telescoping Chaining : not recommended
// class BurgerMeal{

//     //Required
//     private final String bun;//immutablity so final
//     private final String patty;

//     //Optional
//     private Boolean hasCheese;
//     private List<String> toppings;
//     private String drink;
//     private String side;

//     public BurgerMeal(String bun, String patty){

//             this.bun = bun;
//             this.patty = patty;
//     }

//     public BurgerMeal(String bun, String patty, String side){

//             this.bun = bun;
//             this.patty = patty;
//             this.side = side;
//     }

//         public BurgerMeal(String bun, String patty, String side, Boolean hasCheese){

//             this.bun = bun;
//             this.patty = patty;
//             this.side = side;
//             this.hasCheese = hasCheese;
//     }

// }

//Builder Pattern
class BurgerMeal {

    // Required
    private final String bun;// immutablity so final
    private final String patty;

    // Optional
    private final Boolean hasCheese;
    private final List<String> toppings;
    private final String drink;
    private final String side;

    private BurgerMeal(BurgerBuilder builder) {// private construction so that instantiation should be done only through
                                               // Builder

        this.bun = builder.bun;
        this.patty = builder.patty;
        this.hasCheese = builder.hasCheese;
        this.toppings = builder.toppings;
        this.drink = builder.drink;
        this.side = builder.side;
    }

    public static class BurgerBuilder {
        // Required
        private String bun;// immutablity so final
        private String patty;

        // Optional
        private Boolean hasCheese;
        private List<String> toppings;
        private String drink;
        private String side;

        public BurgerBuilder(String bun, String patty) {
            this.bun = bun;
            this.patty = patty;
        }

        public BurgerBuilder withCheese(Boolean hasCheese) {
            this.hasCheese = hasCheese;
            return this;
        }

        public BurgerBuilder withToppings(List<String> toppings) {
            this.toppings = toppings;
            return this;
        }

        public BurgerBuilder withDrink(String drink) {
            this.drink = drink;
            return this;
        }

        public BurgerBuilder withSide(String side) {
            this.side = side;
            return this;
        }

        public BurgerMeal build() {// important
            return new BurgerMeal(this);
        }
    }

}

class Main {
    public static void main(String[] args) {
        BurgerMeal meal = new BurgerMeal.BurgerBuilder("wheat", "veg").build();
        BurgerMeal mealWithCheese = new BurgerMeal.BurgerBuilder("wheat", "veg").withCheese(true).build();
        BurgerMeal mealWithDrink = new BurgerMeal.BurgerBuilder("wheat", "veg").withDrink("Coke").build();

        // BurgerMeal meal =
        // BurgerMeal.builder().withCheese(true).withDrink("Coke").build();
    }
}