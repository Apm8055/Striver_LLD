package BehavioralPattern;

import java.util.ArrayList;
import java.util.List;

// 1. Element Interface
interface Patient {
    void accept(Visitor visitor);
}

// 2. Concrete Elements (Different types of Patients)
class ChildPatient implements Patient {
    private String name;

    public ChildPatient(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public void accept(Visitor visitor) {
        // Double Dispatch: delegates to the specific visit method
        visitor.visit(this);
    }
}

class AdultPatient implements Patient {
    private String name;

    public AdultPatient(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}

class SeniorPatient implements Patient {
    private String name;

    public SeniorPatient(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}

// 3. Visitor Interface (Operations performed by Doctors/Staff)
interface Visitor {
    void visit(ChildPatient childPatient);
    void visit(AdultPatient adultPatient);
    void visit(SeniorPatient seniorPatient);
}

// 4. Concrete Visitors (Specific Operations)
class DiagnosisVisitor implements Visitor {
    @Override
    public void visit(ChildPatient childPatient) {
        System.out.println("Diagnosing child patient: " + childPatient.getName() + " (Pediatric checkup)");
    }

    @Override
    public void visit(AdultPatient adultPatient) {
        System.out.println("Diagnosing adult patient: " + adultPatient.getName() + " (General checkup)");
    }

    @Override
    public void visit(SeniorPatient seniorPatient) {
        System.out.println("Diagnosing senior patient: " + seniorPatient.getName() + " (Geriatric & cardiac checkup)");
    }
}

class BillingVisitor implements Visitor {
    @Override
    public void visit(ChildPatient childPatient) {
        System.out.println("Generating pediatric bill for: " + childPatient.getName() + " -> $50");
    }

    @Override
    public void visit(AdultPatient adultPatient) {
        System.out.println("Generating standard bill for: " + adultPatient.getName() + " -> $100");
    }

    @Override
    public void visit(SeniorPatient seniorPatient) {
        System.out.println("Generating discounted senior bill for: " + seniorPatient.getName() + " -> $70");
    }
}

// 5. Client / Driver Code
public class Main8 {
    public static void main(String[] args) {
        List<Patient> patients = new ArrayList<>();
        patients.add(new ChildPatient("Aarav"));
        patients.add(new AdultPatient("Rohan"));
        patients.add(new SeniorPatient("Mr. Sharma"));

        Visitor diagnosisDoctor = new DiagnosisVisitor();
        Visitor billingDepartment = new BillingVisitor();

        System.out.println("--- Doctor Rounds (Diagnosis) ---");
        for (Patient patient : patients) {
            patient.accept(diagnosisDoctor);
        }

        System.out.println("\n--- Hospital Billing ---");
        for (Patient patient : patients) {
            patient.accept(billingDepartment);
        }
    }
}
