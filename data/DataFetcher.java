package data;

import java.net.URL;
import java.net.HttpURLConnection;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URI;


public class DataFetcher {

    public static String fetchLaLigaStandings(){

        String apiUrl = "https://api.football-data.org/v4/competitions/PD/standings";

        try{

            URL url = new java.net.URI(apiUrl).toURL();

            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("GET");

            conn.setRequestProperty("X-Auth-Token", "98788afce48d4c71967a969409f03a12");

            BufferedReader reader =
                    new BufferedReader(new InputStreamReader(conn.getInputStream()));

            String line;

            StringBuilder result = new StringBuilder();

            while((line = reader.readLine()) != null){

                result.append(line);

            }

            reader.close();

            return result.toString();

        }
        catch(Exception e){

            e.printStackTrace();

            return "Error fetching La Liga data.";

        }
    }

}
