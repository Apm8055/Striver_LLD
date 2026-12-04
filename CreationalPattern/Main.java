package CreationalPattern;

import java.util.HashMap;
import java.util.Map;

// 1. CreationalPattern.Prototype Interface
interface Prototype<T> {
    T clone();
}

// 2. Concrete CreationalPattern.Prototype: CreationalPattern.EmailTemplate
class EmailTemplate implements Prototype<EmailTemplate> {
    private String subject;
    private String htmlBody; // Expensive to load, immutable/shared across clones
    private Map<String, String> placeholders; // Mutable per email, must be deep-copied

    // Heavy constructor (simulates loading template from DB/file system)
    public EmailTemplate(String subject, String htmlBody) {
        this.subject = subject;
        this.htmlBody = htmlBody;
        this.placeholders = new HashMap<>();
        System.out.println("Heavy operation: Loaded base email template from storage.");
    }

    // Copy constructor for clean cloning & deep copying
    private EmailTemplate(EmailTemplate source) {
        this.subject = source.subject;
        this.htmlBody = source.htmlBody; // Safe to share string reference (immutable)
        // Deep copy of the mutable map so changes don't affect the original or other clones
        this.placeholders = new HashMap<>(source.placeholders);
    }

    public void setPlaceholder(String key, String value) {
        this.placeholders.put(key, value);
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    @Override
    public EmailTemplate clone() {
        return new EmailTemplate(this);
    }

    public void send(String recipientEmail) {
        String renderedBody = htmlBody;
        for (Map.Entry<String, String> entry : placeholders.entrySet()) {
            renderedBody = renderedBody.replace("{{" + entry.getKey() + "}}", entry.getValue());
        }
        System.out.println("To: " + recipientEmail);
        System.out.println("Subject: " + subject);
        System.out.println("Body: " + renderedBody);
        System.out.println("--------------------------------------------------");
    }
}

// 3. CreationalPattern.Prototype Registry (Template Cache)
class EmailTemplateRegistry {
    private static final Map<String, EmailTemplate> registry = new HashMap<>();

    public static void registerTemplate(String key, EmailTemplate template) {
        registry.put(key, template);
    }

    public static EmailTemplate getTemplate(String key) {
        EmailTemplate prototype = registry.get(key);
        if (prototype == null) {
            throw new IllegalArgumentException("Template not found: " + key);
        }
        return prototype.clone(); // Always return a clone, never the original reference
    }
}

// 4. Client Code
public class Main {
    public static void main(String[] args) {
        // Step 1: Load the heavy base template ONCE and register it
        EmailTemplate welcomeBase = new EmailTemplate(
                "Welcome to takeUforward!",
                "<h1>Hi {{name}},</h1><p>Your {{plan}} account is active.</p>"
        );
        welcomeBase.setPlaceholder("plan", "Pro"); // Default placeholder
        EmailTemplateRegistry.registerTemplate("WELCOME", welcomeBase);

        // Step 2: Clone for User 1 (No heavy constructor called)
        EmailTemplate rahulEmail = EmailTemplateRegistry.getTemplate("WELCOME");
        rahulEmail.setPlaceholder("name", "Rahul");
        rahulEmail.send("rahul@example.com");

        // Step 3: Clone for User 2 (Independent map, does not overwrite Rahul)
        EmailTemplate priyaEmail = EmailTemplateRegistry.getTemplate("WELCOME");
        priyaEmail.setPlaceholder("name", "Priya");
        priyaEmail.setPlaceholder("plan", "Enterprise");
        priyaEmail.send("priya@example.com");
    }
}
