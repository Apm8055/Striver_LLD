package CreationalPattern;

// 1. Abstract Products
interface PaymentGateway {
    void processPayment(double amount);
}

interface Invoice {
    void generateInvoice();
}

// 2. Concrete Products - India Family (Razorpay + GST)
class RazorpayGateway implements PaymentGateway {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing INR " + amount + " via Razorpay Gateway.");
    }
}

class GSTInvoice implements Invoice {
    @Override
    public void generateInvoice() {
        System.out.println("Generating GST-compliant Indian CreationalPattern.Invoice.");
    }
}

// 2. Concrete Products - US Family (Stripe + US Tax)
class StripeGateway implements PaymentGateway {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing USD " + amount + " via Stripe Gateway.");
    }
}

class USInvoice implements Invoice {
    @Override
    public void generateInvoice() {
        System.out.println("Generating US Sales-Tax CreationalPattern.Invoice.");
    }
}

// 3. Abstract Factory
interface RegionFactory {
    PaymentGateway createPaymentGateway(String gatewayType);
    Invoice createInvoice();
}

// 4. Concrete Factories
class IndiaFactory implements RegionFactory {
    @Override
    public PaymentGateway createPaymentGateway(String gatewayType) {
        if (gatewayType.equalsIgnoreCase("razorpay")) {
            return new RazorpayGateway();
        }
        throw new IllegalArgumentException("Unsupported gateway for India: " + gatewayType);
    }

    @Override
    public Invoice createInvoice() {
        return new GSTInvoice();
    }
}

class USFactory implements RegionFactory {
    @Override
    public PaymentGateway createPaymentGateway(String gatewayType) {
        if (gatewayType.equalsIgnoreCase("stripe")) {
            return new StripeGateway();
        }
        throw new IllegalArgumentException("Unsupported gateway for US: " + gatewayType);
    }

    @Override
    public Invoice createInvoice() {
        return new USInvoice();
    }
}

// 5. Client Code
class CheckoutService {
    private final PaymentGateway paymentGateway;
    private final Invoice invoice;

    public CheckoutService(RegionFactory factory, String gatewayType) {
        this.paymentGateway = factory.createPaymentGateway(gatewayType);
        this.invoice = factory.createInvoice();
    }

    public void completeOrder(double amount) {
        paymentGateway.processPayment(amount);
        invoice.generateInvoice();
    }

    // segregated this main function from the CreationalPattern.Main class.
    public static void main(String[] args) {
        // Indian Checkout Flow
        RegionFactory indiaFactory = new IndiaFactory();
        CheckoutService indiaCheckout = new CheckoutService(indiaFactory, "razorpay");
        indiaCheckout.completeOrder(1500.00);

        System.out.println("---");

        // US Checkout Flow
        RegionFactory usFactory = new USFactory();
        CheckoutService usCheckout = new CheckoutService(usFactory, "stripe");
        usCheckout.completeOrder(49.99);
    }
}

//// CreationalPattern.Main Driver
//public class CreationalPattern.Main {
//
//}