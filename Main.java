import model.Team;
import engine.MatchSimulator;
import engine.TacticalAnalyzer;
import data.DataFetcher;


public class Main {

    public static void main(String[] args) {

        System.out.println("========== ADAPTIVE MATCH INTELLIGENCE SYSTEM ==========\n");

        // Fetch La Liga standings (raw JSON)
        System.out.println("Fetching La Liga data from API...\n");
        String laLigaData = DataFetcher.fetchLaLigaStandings();
        System.out.println(laLigaData);

        System.out.println("\n========== TEAM SETUP ==========\n");

        // Example teams (ratings based on general performance)
        Team teamA = new Team(
                "Barcelona",
                85,
                88,
                82,
                65,
                32,
                18
        );

        Team teamB = new Team(
                "Real Madrid",
                88,
                90,
                85,
                70,
                30,
                20
        );

        teamA.displayTeam();
        teamB.displayTeam();

        
        // Tactical analysis
        TacticalAnalyzer.analyzeMatch(teamA, teamB);

        // Match simulation
        MatchSimulator.simulateMatch(teamA, teamB);

        System.out.println("\n========== PROGRAM COMPLETE ==========");
    }
}