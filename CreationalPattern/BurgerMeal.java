package CreationalPattern;

public class BurgerMeal {
    // Required parameters
    private final String bunType;
    private final String patty;

    // Optional parameters
    private final boolean hasCheese;
    private final boolean hasLettuce;
    private final String drink;

    // Private constructor enforced via Builder
    private BurgerMeal(BurgerBuilder builder) {
        this.bunType = builder.bunType;
        this.patty = builder.patty;
        this.hasCheese = builder.hasCheese;
        this.hasLettuce = builder.hasLettuce;
        this.drink = builder.drink;
    }

    // Getters (No setters to keep the object immutable)
    public String getBunType() { return bunType; }
    public String getPatty() { return patty; }
    public boolean hasCheese() { return hasCheese; }
    public boolean hasLettuce() { return hasLettuce; }
    public String getDrink() { return drink; }

    @Override
    public String toString() {
        return "CreationalPattern.BurgerMeal [bun=" + bunType + ", patty=" + patty +
                ", cheese=" + hasCheese + ", lettuce=" + hasLettuce +
                ", drink=" + drink + "]";
    }

    // Static Inner Builder Class
    public static class BurgerBuilder {
        // Required fields
        private final String bunType;
        private final String patty;

        // Optional fields initialized to default values
        private boolean hasCheese = false;
        private boolean hasLettuce = false;
        private String drink = "None";

        // Builder constructor for mandatory fields
        public BurgerBuilder(String bunType, String patty) {
            this.bunType = bunType;
            this.patty = patty;
        }

        // Fluent setters for optional fields
        public BurgerBuilder addCheese(boolean hasCheese) {
            this.hasCheese = hasCheese;
            return this;
        }

        public BurgerBuilder addLettuce(boolean hasLettuce) {
            this.hasLettuce = hasLettuce;
            return this;
        }

        public BurgerBuilder withDrink(String drink) {
            this.drink = drink;
            return this;
        }

        // Build method returning the final Product
        public BurgerMeal build() {
            return new BurgerMeal(this);
        }
    }

    // Client Code
    public static void main(String[] args) {
        // Creating an object with only required fields
        BurgerMeal basicBurger = new BurgerMeal.BurgerBuilder("Sesame", "Veg")
                .build();

        // Creating a customized object using method chaining
        BurgerMeal comboMeal = new BurgerMeal.BurgerBuilder("Brioche", "Chicken")
                .addCheese(true)
                .withDrink("Coke")
                .build();

        System.out.println(basicBurger);
        System.out.println(comboMeal);
    }
}
