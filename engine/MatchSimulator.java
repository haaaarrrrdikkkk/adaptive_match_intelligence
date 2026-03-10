package engine;

import model.Team;
import java.util.Random;

public class MatchSimulator {

    public static void simulateMatch(Team teamA, Team teamB) {

        System.out.println("\n========== MATCH SIMULATION ==========\n");

        // Calculate expected goals using attacking and defensive strength
        double xGA = calculateExpectedGoals(teamA, teamB);
        double xGB = calculateExpectedGoals(teamB, teamA);

        System.out.println("Expected Goals (xG):");
        System.out.println(teamA.getName() + ": " + String.format("%.2f", xGA));
        System.out.println(teamB.getName() + ": " + String.format("%.2f", xGB));

        int goalsA = generateGoals(xGA);
        int goalsB = generateGoals(xGB);

        System.out.println("\n========== FINAL SCORE ==========");
        System.out.println(teamA.getName() + " " + goalsA + " - " + goalsB + " " + teamB.getName());

        if(goalsA > goalsB){
            System.out.println("Winner: " + teamA.getName());
        }
        else if(goalsB > goalsA){
            System.out.println("Winner: " + teamB.getName());
        }
        else{
            System.out.println("Result: Draw");
        }

        System.out.println("\n========== MATCH ANALYTICS ==========");

        double possessionA = calculatePossession(teamA, teamB);
        double possessionB = 100 - possessionA;

        System.out.println("Possession:");
        System.out.println(teamA.getName() + ": " + String.format("%.1f", possessionA) + "%");
        System.out.println(teamB.getName() + ": " + String.format("%.1f", possessionB) + "%");

        double winProbA = calculateWinProbability(teamA, teamB);
        double winProbB = 1 - winProbA;

        System.out.println("\nWin Probability:");
        System.out.println(teamA.getName() + ": " + String.format("%.1f", winProbA*100) + "%");
        System.out.println(teamB.getName() + ": " + String.format("%.1f", winProbB*100) + "%");

        System.out.println("\n========== SIMULATION COMPLETE ==========\n");
    }


    // xG calculation
    private static double calculateExpectedGoals(Team attackTeam, Team defendTeam){

        double attackStrength = attackTeam.getAttackRating();
        double defenseStrength = defendTeam.getDefenseRating();

        double goalFactor = (attackTeam.getGoalsScored() / 10.0);

        double xG = (attackStrength * 0.6 + goalFactor) - (defenseStrength * 0.3);

        if(xG < 0.2){
            xG = 0.2;
        }

        return xG;
    }


    // convert xG to actual goals
    private static int generateGoals(double xG){

        Random rand = new Random();

        int goals = 0;

        for(int i=0;i<5;i++){
            if(rand.nextDouble() < (xG/5)){
                goals++;
            }
        }

        return goals;
    }


    // possession calculation
    private static double calculatePossession(Team teamA, Team teamB){

        double midfieldA = teamA.getMidfieldRating();
        double midfieldB = teamB.getMidfieldRating();

        return (midfieldA/(midfieldA+midfieldB))*100;
    }


    // win probability model
    private static double calculateWinProbability(Team teamA, Team teamB){

        double strengthA =
                teamA.getAttackRating()
                + teamA.getMidfieldRating()
                + teamA.getRecentForm();

        double strengthB =
                teamB.getAttackRating()
                + teamB.getMidfieldRating()
                + teamB.getRecentForm();

        return strengthA/(strengthA+strengthB);
    }
}