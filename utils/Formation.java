package utils;

public class Formation {

    private String formationName;
    private int defenders;
    private int midfielders;
    private int forwards;

    // Constructor
    public Formation(String formationName, int defenders, int midfielders, int forwards) {

        this.formationName = formationName;
        this.defenders = defenders;
        this.midfielders = midfielders;
        this.forwards = forwards;
    }

    // Display formation structure
    public void displayFormation() {

        System.out.println("Formation: " + formationName);
        System.out.println("Defenders: " + defenders);
        System.out.println("Midfielders: " + midfielders);
        System.out.println("Forwards: " + forwards);
        System.out.println("-----------------------------------");
    }

    // Detect attacking formations
    public boolean isAttackingFormation() {

        return forwards >= 3;
    }

    // Detect defensive formations
    public boolean isDefensiveFormation() {

        return defenders >= 5;
    }

    // Detect balanced formations
    public boolean isBalancedFormation() {

        return midfielders >= 4 && forwards <= 2;
    }

    // Getters
    public String getFormationName() {
        return formationName;
    }

    public int getDefenders() {
        return defenders;
    }

    public int getMidfielders() {
        return midfielders;
    }

    public int getForwards() {
        return forwards;
    }
}