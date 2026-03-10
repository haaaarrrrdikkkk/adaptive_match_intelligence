package model;

public class Team {

    private String name;

    private int attackRating;
    private int midfieldRating;
    private int defenseRating;

    private int goalsScored;
    private int goalsConceded;

    private int recentForm;


    public Team(String name,
                int attackRating,
                int midfieldRating,
                int defenseRating,
                int goalsScored,
                int goalsConceded,
                int recentForm){

        this.name = name;
        this.attackRating = attackRating;
        this.midfieldRating = midfieldRating;
        this.defenseRating = defenseRating;
        this.goalsScored = goalsScored;
        this.goalsConceded = goalsConceded;
        this.recentForm = recentForm;
    }


    public String getName(){
        return name;
    }

    public int getAttackRating(){
        return attackRating;
    }

    public int getMidfieldRating(){
        return midfieldRating;
    }

    public int getDefenseRating(){
        return defenseRating;
    }

    public int getGoalsScored(){
        return goalsScored;
    }

    public int getGoalsConceded(){
        return goalsConceded;
    }

    public int getRecentForm(){
        return recentForm;
    }


    public void displayTeam(){

        System.out.println("\nTeam: " + name);

        System.out.println("Attack Rating: " + attackRating);
        System.out.println("Midfield Rating: " + midfieldRating);
        System.out.println("Defense Rating: " + defenseRating);

        System.out.println("Goals Scored: " + goalsScored);
        System.out.println("Goals Conceded: " + goalsConceded);

        System.out.println("Recent Form Score: " + recentForm);

    }
}


