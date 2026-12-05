abstract class LoanApprover {

    protected LoanApprover nextApprover;

    // Set the next approver
    public void setNextApprover(LoanApprover nextApprover) {
        this.nextApprover = nextApprover;
    }

    // Abstract method to approve loan
    public abstract void approveLoan(double amount);
}

// Manager class
class Manager extends LoanApprover {

    public void approveLoan(double amount) {
        if (amount <= 1000) {
            System.out.println("Manager approved loan of $" + amount);
        } else if (nextApprover != null) {
            nextApprover.approveLoan(amount);
        }
    }
}

// Senior Manager class
class SeniorManager extends LoanApprover {

    public void approveLoan(double amount) {
        if (amount <= 10000) {
            System.out.println("Senior Manager approved loan of $" + amount);
        } else if (nextApprover != null) {
            nextApprover.approveLoan(amount);
        }
    }
}

// Director class
class Director extends LoanApprover {

    public void approveLoan(double amount) {
        if (amount <= 100000) {
            System.out.println("Director approved loan of $" + amount);
        } else {
            System.out.println("Loan of $" + amount
                    + " exceeds approval limit.");
        }
    }
}

// Main class
public class LoanApprovals {

    public static void main(String[] args) {

        // Create approvers
        LoanApprover manager = new Manager();
        LoanApprover seniorManager = new SeniorManager();
        LoanApprover director = new Director();

        // Create the chain
        manager.setNextApprover(seniorManager);
        seniorManager.setNextApprover(director);

        // Test loan applications
        manager.approveLoan(1000);
        manager.approveLoan(10000);
        manager.approveLoan(100000);
        manager.approveLoan(200000);
    }
}