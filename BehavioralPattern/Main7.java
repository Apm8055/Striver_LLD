package BehavioralPattern;

// 1. Abstract Handler
abstract class Approver {
    protected Approver nextApprover;

    public void setNextApprover(Approver nextApprover) {
        this.nextApprover = nextApprover;
    }

    public abstract void processLeaveRequest(int leaveDays);
}

// 2. Concrete Handler 1: Supervisor (Approves up to 3 days)
class Supervisor extends Approver {
    @Override
    public void processLeaveRequest(int leaveDays) {
        if (leaveDays <= 3) {
            System.out.println("Supervisor approved leave for " + leaveDays + " days.");
        } else if (nextApprover != null) {
            nextApprover.processLeaveRequest(leaveDays);
        }
    }
}

// 3. Concrete Handler 2: Manager (Approves up to 7 days)
class Manager extends Approver {
    @Override
    public void processLeaveRequest(int leaveDays) {
        if (leaveDays <= 7) {
            System.out.println("Manager approved leave for " + leaveDays + " days.");
        } else if (nextApprover != null) {
            nextApprover.processLeaveRequest(leaveDays);
        }
    }
}

// 4. Concrete Handler 3: Director (Approves up to 14 days)
class Director extends Approver {
    @Override
    public void processLeaveRequest(int leaveDays) {
        if (leaveDays <= 14) {
            System.out.println("Director approved leave for " + leaveDays + " days.");
        } else if (nextApprover != null) {
            nextApprover.processLeaveRequest(leaveDays);
        } else {
            System.out.println("Leave request for " + leaveDays + " days is denied (exceeds max limit).");
        }
    }
}

// 5. Client Code
public class Main7 {
    public static void main(String[] args) {
        // Create approvers
        Approver supervisor = new Supervisor();
        Approver manager = new Manager();
        Approver director = new Director();

        // Build the chain: Supervisor -> Manager -> Director
        supervisor.setNextApprover(manager);
        manager.setNextApprover(director);

        // Test requests
        supervisor.processLeaveRequest(2);   // Handled by Supervisor
        supervisor.processLeaveRequest(5);   // Forwarded to Manager
        supervisor.processLeaveRequest(10);  // Forwarded to Director
        supervisor.processLeaveRequest(20);  // Reaches end of chain -> Denied
    }
}
