package StructuralPattern;

// 1. Base Component
interface BasePizza {
    int cost();
    String getDescription();
}

// 2. Concrete Components (Base Pizzas)
class Margherita implements BasePizza {
    @Override
    public int cost() {
        return 100;
    }

    @Override
    public String getDescription() {
        return "Margherita";
    }
}

class FarmHouse implements BasePizza {
    @Override
    public int cost() {
        return 200;
    }

    @Override
    public String getDescription() {
        return "FarmHouse";
    }
}

// 3. Abstract Decorator ("is-a" and "has-a" BasePizza)
abstract class ToppingDecorator implements BasePizza {
    protected BasePizza pizza;

    public ToppingDecorator(BasePizza pizza) {
        this.pizza = pizza;
    }
}

// 4. Concrete Decorators (Toppings)
class ExtraCheese extends ToppingDecorator {
    public ExtraCheese(BasePizza pizza) {
        super(pizza);
    }

    @Override
    public int cost() {
        return this.pizza.cost() + 10;
    }

    @Override
    public String getDescription() {
        return this.pizza.getDescription() + " + Extra Cheese";
    }
}

class Mushroom extends ToppingDecorator {
    public Mushroom(BasePizza pizza) {
        super(pizza);
    }

    @Override
    public int cost() {
        return this.pizza.cost() + 15;
    }

    @Override
    public String getDescription() {
        return this.pizza.getDescription() + " + Mushroom";
    }
}

// 5. Client Usage
public class Main2 {
    public static void main(String[] args) {
        // Margherita (100) + Extra Cheese (10) + Mushroom (15) = 125
        BasePizza pizza = new Mushroom(new ExtraCheese(new Margherita()));
        System.out.println(pizza.getDescription() + " -> Cost: " + pizza.cost());
    }
}

