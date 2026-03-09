package suppStud;

import java.util.ArrayList;
import java.util.Scanner;

public class StudLib {
    private ArrayList<StudProfile> profiles;
    private Scanner sc;

    public StudLib(ArrayList<StudProfile> profiles, Scanner sc) {
        this.profiles = profiles;
        this.sc = sc;
    }

    //Runs library menu
    public void runLibMenu() {
        boolean running = true;
        while (running) {
            System.out.println("\nStudent Library Menu:");
            System.out.println("1. Access Resources");
            System.out.println("2. Complete Intake Quiz");
            System.out.println("3. Exit");

            System.out.print("Select an option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    accessResources(); // Implement this method to display resources
                    break;
                case 2:
                    accessIntakeQuiz(); // Access quiz
                    break;
                case 3:
                    running = false; // Exit the menu
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    //UNFINISHED
    private void accessResources() {
        System.out.println("Here are some resources:");
        // Add resource links / information here
    }

    //The quiz is called from here StudLib which is called from StudHub
    private void accessIntakeQuiz() {
        int selectedProfileIndex = StudProfile.selectProfile(profiles, sc);
        if (selectedProfileIndex != -1) {
            StudProfile selectedProfile = profiles.get(selectedProfileIndex);
            StudReqs reqs = new StudReqs(selectedProfile); // Instantiate StudReqs with the selected profile
            reqs.runQuiz(sc); // Run the quiz
        } else {
            System.out.println("No valid profile selected.");
        }
    }
}