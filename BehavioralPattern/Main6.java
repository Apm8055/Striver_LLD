package BehavioralPattern;

// 1. State Interface: Defines all actions an Order can perform
interface OrderState {
    void next(OrderContext order);
    void cancel(OrderContext order);
    String getStatus();
}

// 2. Context Class: Maintains the current state and delegates behavior
class OrderContext {
    private OrderState currentState;

    public OrderContext() {
        // Initial state when a user places an order on Swiggy
        this.currentState = new OrderPlacedState();
    }

    public void setState(OrderState state) {
        this.currentState = state;
    }

    public void nextState() {
        currentState.next(this);
    }

    public void cancelOrder() {
        currentState.cancel(this);
    }

    public void printStatus() {
        System.out.println("Current Order Status: " + currentState.getStatus());
    }
}

// 3. Concrete States

class OrderPlacedState implements OrderState {
    @Override
    public void next(OrderContext order) {
        System.out.println("Restaurant accepted the order. Moving to Preparing...");
        order.setState(new PreparingState());
    }

    @Override
    public void cancel(OrderContext order) {
        System.out.println("Order cancelled. Full refund initiated.");
        order.setState(new CancelledState());
    }

    @Override
    public String getStatus() {
        return "ORDER_PLACED";
    }
}

class PreparingState implements OrderState {
    @Override
    public void next(OrderContext order) {
        System.out.println("Food is packed and picked up by delivery partner.");
        order.setState(new OutForDeliveryState());
    }

    @Override
    public void cancel(OrderContext order) {
        System.out.println("Order cancelled during preparation. Partial refund initiated.");
        order.setState(new CancelledState());
    }

    @Override
    public String getStatus() {
        return "PREPARING";
    }
}

class OutForDeliveryState implements OrderState {
    @Override
    public void next(OrderContext order) {
        System.out.println("Delivery partner reached location. Order delivered!");
        order.setState(new DeliveredState());
    }

    @Override
    public void cancel(OrderContext order) {
        System.out.println("Cannot cancel! Delivery partner is already out for delivery.");
    }

    @Override
    public String getStatus() {
        return "OUT_FOR_DELIVERY";
    }
}

class DeliveredState implements OrderState {
    @Override
    public void next(OrderContext order) {
        System.out.println("Order is already delivered. No further transitions.");
    }

    @Override
    public void cancel(OrderContext order) {
        System.out.println("Cannot cancel an order that has already been delivered.");
    }

    @Override
    public String getStatus() {
        return "DELIVERED";
    }
}

class CancelledState implements OrderState {
    @Override
    public void next(OrderContext order) {
        System.out.println("Order is cancelled. Cannot proceed further.");
    }

    @Override
    public void cancel(OrderContext order) {
        System.out.println("Order is already cancelled.");
    }

    @Override
    public String getStatus() {
        return "CANCELLED";
    }
}

// 4. Client / Driver Code
public class Main6 {
    public static void main(String[] args) {
        System.out.println("--- Order 1: Normal Flow ---");
        OrderContext order1 = new OrderContext();
        order1.printStatus();

        order1.nextState(); // Moves to PREPARING
        order1.printStatus();

        order1.nextState(); // Moves to OUT_FOR_DELIVERY
        order1.printStatus();

        order1.cancelOrder(); // Fails: cannot cancel now

        order1.nextState(); // Moves to DELIVERED
        order1.printStatus();

        System.out.println("\n--- Order 2: Cancellation Flow ---");
        OrderContext order2 = new OrderContext();
        order2.nextState(); // Moves to PREPARING
        order2.cancelOrder(); // Moves to CANCELLED
        order2.printStatus();
        order2.nextState(); // Fails: already cancelled
    }
}