package StructuralPattern;

import java.util.ArrayList;
import java.util.List;

// Component interface
interface CartItem {
    String getName();
    double getPrice();
    void display(String indent);
}

// Leaf: individual product
class Product implements CartItem {
    private final String name;
    private final double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public void display(String indent) {
        System.out.println(indent + "- " + name + ": ₹" + price);
    }
}

// Composite: product bundle (can contain products and other bundles)
class ProductBundle implements CartItem {
    private final String bundleName;
    private final List<CartItem> items = new ArrayList<>();

    public ProductBundle(String bundleName) {
        this.bundleName = bundleName;
    }

    public void addItem(CartItem item) {
        items.add(item);
    }

    public void removeItem(CartItem item) {
        items.remove(item);
    }

    @Override
    public String getName() {
        return bundleName;
    }

    @Override
    public double getPrice() {
        double total = 0.0;
        for (CartItem item : items) {
            total += item.getPrice();
        }
        return total;
    }

    @Override
    public void display(String indent) {
        System.out.println(indent + "+ Bundle: " + bundleName + " (Total: ₹" + getPrice() + ")");
        for (CartItem item : items) {
            item.display(indent + "  ");
        }
    }
}

public class Main4 {
    public static void main(String[] args) {
        CartItem mouse = new Product("Wireless Mouse", 799.0);
        CartItem keyboard = new Product("Mechanical Keyboard", 2499.0);
        CartItem charger = new Product("USB-C Charger", 1299.0);

        ProductBundle deskSetupBundle = new ProductBundle("Desk Setup Combo");
        deskSetupBundle.addItem(mouse);
        deskSetupBundle.addItem(keyboard);

        ProductBundle ultimateBundle = new ProductBundle("Work From Home Kit");
        ultimateBundle.addItem(deskSetupBundle);
        ultimateBundle.addItem(charger);

        ultimateBundle.display("");
        System.out.println("Final Price: ₹" + ultimateBundle.getPrice());
    }
}