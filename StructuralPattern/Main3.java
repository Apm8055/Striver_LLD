package StructuralPattern;

// Subsystem 1: Product1 Retrieval
class Product1 {
    int id;
    public Product1(int id) {
        this.id = id;
    }
}

class Product1DAO {
    public Product1 getProduct1(int Product1Id) {
        System.out.println("Fetching Product1 details for ID: " + Product1Id);
        return new Product1(Product1Id);
    }
}

// Subsystem 2: Payment Processing
class Payment {
    public boolean makePayment() {
        System.out.println("Processing payment...");
        return true;
    }
}

// Subsystem 3: Invoice Generation
class Invoice {
    public void generateInvoice() {
        System.out.println("Generating invoice...");
    }
}

// Subsystem 4: Notifications
class SendNotification {
    public void sendNotification() {
        System.out.println("Sending order confirmation notification...");
    }
}

// The Facade Class
class OrderFacade {
    private Product1DAO Product1DAO;
    private Payment payment;
    private Invoice invoice;
    private SendNotification notification;

    public OrderFacade() {
        this.Product1DAO = new Product1DAO();
        this.payment = new Payment();
        this.invoice = new Invoice();
        this.notification = new SendNotification();
    }

    // Unified method exposed to the client
    public void createOrder(int Product1Id) {
        Product1 Product1 = Product1DAO.getProduct1(Product1Id);
        boolean isPaid = payment.makePayment();

        if (isPaid) {
            invoice.generateInvoice();
            notification.sendNotification();
            System.out.println("Order created successfully!");
        }
    }
}

// Client Code
public class Main3 {
    public static void main(String[] args) {
        OrderFacade orderFacade = new OrderFacade();
        orderFacade.createOrder(101);
    }
}
