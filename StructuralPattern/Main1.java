package StructuralPattern;

// 1. Target Interface (what your payment/checkout service expects)
interface PaymentGateway {
    void pay(String transactionId, double amountInUsd);
}

// 2. Adaptees (incompatible third-party SDKs/APIs)
class RazorpaySdk {
    public void createPayment(String refId, int amountInPaise, String phone) {
        System.out.println("Razorpay [" + refId + "] charged " + amountInPaise + " paise for " + phone);
    }
}

class StripeSdk {
    public void makeCharge(String orderRef, long amountInCents, String currency) {
        System.out.println("Stripe [" + orderRef + "] charged " + amountInCents + " " + currency);
    }
}

// 3. Adapters (translate target calls to each provider's format)
class RazorpayAdapter implements PaymentGateway {
    private final RazorpaySdk razorpaySdk;
    private final String customerPhone;
    private static final double USD_TO_INR = 84.0;

    public RazorpayAdapter(RazorpaySdk razorpaySdk, String customerPhone) {
        this.razorpaySdk = razorpaySdk;
        this.customerPhone = customerPhone;
    }

    @Override
    public void pay(String transactionId, double amountInUsd) {
        int amountInPaise = (int) Math.round(amountInUsd * USD_TO_INR * 100);
        razorpaySdk.createPayment(transactionId, amountInPaise, customerPhone);
    }
}

class StripeAdapter implements PaymentGateway {
    private final StripeSdk stripeSdk;

    public StripeAdapter(StripeSdk stripeSdk) {
        this.stripeSdk = stripeSdk;
    }

    @Override
    public void pay(String transactionId, double amountInUsd) {
        long amountInCents = Math.round(amountInUsd * 100);
        stripeSdk.makeCharge(transactionId, amountInCents, "USD");
    }
}

// 4. Client (decoupled from concrete gateway SDKs)
class PaymentService {
    private final PaymentGateway gateway;

    public PaymentService(PaymentGateway gateway) {
        this.gateway = gateway;
    }

    public void checkout(String transactionId, double amountInUsd) {
        gateway.pay(transactionId, amountInUsd);
    }
}

public class Main1 {
    public static void main(String[] args) {
        PaymentService razorpayService = new PaymentService(
                new RazorpayAdapter(new RazorpaySdk(), "+919876543210")
        );
        razorpayService.checkout("TXN_101", 25.0);

        PaymentService stripeService = new PaymentService(
                new StripeAdapter(new StripeSdk())
        );
        stripeService.checkout("TXN_102", 25.0);
    }
}

