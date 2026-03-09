package suppStud;
// This class manages the eligibility quiz for financial aid. The runQuiz() method gets the user's input, which includes annual income, number of dependents, 
//and health status. Individual methods, such as getIncome(), getDependents(), and getHealthStatus(), are first used to gauge the users situation.
//If it's a little more complicated, recursive calls allow for thorough gathering of information for each dependent. The determineEligibility() method 
//assesses whether the user qualifies for financial aid based on the provided criteria


import java.util.Scanner;
import java.util.InputMismatchException;

public class StudReqs {
    private StudProfile currentProfile;

    public StudReqs(StudProfile profile) {
        this.currentProfile = profile;
    }

    //Method running quiz using individual getters for each question. 
    public void runQuiz(Scanner sc) {
        try {
            double income = getIncome(sc);
            int dependents = getDependents(sc);
            boolean hasDisability = getHealthStatus(sc); 
            
            String result = determineEligibility(income, dependents, hasDisability);
            System.out.println(result);
            
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
            System.out.println("Please answer the questions again.");
            runQuiz(sc); // Recursive call to restart the quiz upon error
        }
    }

    private double getIncome(Scanner sc) {
        System.out.print("Please enter your annual income: ");
        double income = sc.nextDouble();
        sc.nextLine(); // Consume the newline character

        if (income < 0) {
            throw new IllegalArgumentException("Income cannot be negative.");
        }
        return income;
    }

    private int getDependents(Scanner sc) {
        System.out.print("How many dependents do you have? ");
        int dependents = sc.nextInt();
        sc.nextLine(); // Consume the newline character

        if (dependents < 0) {
            throw new IllegalArgumentException("Number of dependents cannot be negative.");
        }

        // Gather information about each dependent
        if (dependents > 0) {
            gatherDependentInformation(sc, dependents);
        }

        return dependents;
    }

    private boolean getHealthStatus(Scanner sc) {
        System.out.print("Do you have any debilitating health issues or disabilities? (yes/no): ");
        String response = sc.next().toLowerCase();
        sc.nextLine();

        if (!response.equals("yes") && !response.equals("no")) {
            throw new IllegalArgumentException("Please answer with 'yes' or 'no'.");
        }

        return response.equals("yes");
    }

    private void gatherDependentInformation(Scanner sc, int numDependents) {
        if (numDependents <= 0) return; // Recursion base case

        System.out.println("Entering details for dependent " + (numDependents) + ":");
        
        System.out.print("Enter age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Does this individual have any disabilities? (yes/no): ");
        String disabilityResponse = sc.next().toLowerCase();
        sc.nextLine();
        
        boolean hasDisability = disabilityResponse.equals("yes");
        
        System.out.println("Entry: " + "Age: " + age + ", Disability: " + hasDisability);
        // Recursive call for the next dependent
        gatherDependentInformation(sc, numDependents - 1);
    }

    private String determineEligibility(double income, int dependents, boolean hasDisability) {
        // Eligibility logic based on income, dependents, and health
        if (income < 25000 || dependents > 2 || hasDisability) {
            return "You are eligible for financial aid.";
        } else if (income < 50000) {
            return "You may be eligible for some financial aid or scholarships.";
        } else {
            return "Unfortunately, you may not qualify for financial aid based on your income and other considerations.";
        }
      
    }
}