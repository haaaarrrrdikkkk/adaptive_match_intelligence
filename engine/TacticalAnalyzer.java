package engine;

import model.Team;

public class TacticalAnalyzer {

    public static void analyzeMatch(Team teamA, Team teamB){

        System.out.println("\n========== TACTICAL ANALYSIS ==========\n");

        int attackA = teamA.getAttackRating();
        int defenseA = teamA.getDefenseRating();
        int midfieldA = teamA.getMidfieldRating();

        int attackB = teamB.getAttackRating();
        int defenseB = teamB.getDefenseRating();
        int midfieldB = teamB.getMidfieldRating();


        System.out.println("Team A: " + teamA.getName());
        System.out.println("Attack Rating: " + attackA);
        System.out.println("Midfield Rating: " + midfieldA);
        System.out.println("Defense Rating: " + defenseA);

        System.out.println();

        System.out.println("Team B: " + teamB.getName());
        System.out.println("Attack Rating: " + attackB);
        System.out.println("Midfield Rating: " + midfieldB);
        System.out.println("Defense Rating: " + defenseB);


        System.out.println("\n========== POSSESSION ANALYSIS ==========");

        if(midfieldA > midfieldB + 5){
            System.out.println(teamA.getName() + " likely to dominate possession.");
        }
        else if(midfieldB > midfieldA + 5){
            System.out.println(teamB.getName() + " likely to dominate possession.");
        }
        else{
            System.out.println("Midfield battle expected to be balanced.");
        }


        System.out.println("\n========== ATTACK VS DEFENSE ==========");

        if(attackA > defenseB){
            System.out.println(teamA.getName() + " attacking line stronger than opponent defense.");
        }

        if(attackB > defenseA){
            System.out.println(teamB.getName() + " attacking line stronger than opponent defense.");
        }


        System.out.println("\n========== COUNTER ATTACK POTENTIAL ==========");

        if(defenseA > attackB && midfieldB > midfieldA){
            System.out.println(teamA.getName() + " suited for counter attacking strategy.");
        }

        if(defenseB > attackA && midfieldA > midfieldB){
            System.out.println(teamB.getName() + " suited for counter attacking strategy.");
        }


        System.out.println("\n========== TEAM FORM ANALYSIS ==========");

        if(teamA.getRecentForm() > teamB.getRecentForm()){
            System.out.println(teamA.getName() + " has better recent form.");
        }
        else if(teamB.getRecentForm() > teamA.getRecentForm()){
            System.out.println(teamB.getName() + " has better recent form.");
        }
        else{
            System.out.println("Both teams have similar recent form.");
        }


        System.out.println("\n========== TACTICAL SUMMARY ==========");

        int strengthA =
                attackA + midfieldA + defenseA + teamA.getRecentForm();

        int strengthB =
                attackB + midfieldB + defenseB + teamB.getRecentForm();

        if(strengthA > strengthB){
            System.out.println("Overall tactical advantage: " + teamA.getName());
        }
        else if(strengthB > strengthA){
            System.out.println("Overall tactical advantage: " + teamB.getName());
        }
        else{
            System.out.println("Teams appear evenly matched tactically.");
        }

        System.out.println("\n========== ANALYSIS COMPLETE ==========\n");

    }

}