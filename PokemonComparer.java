import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import org.json.JSONObject;
import org.json.JSONArray;
import java.util.Scanner;

public class PokemonComparer {

    public static JSONObject getPokemonData(String pokemonName) {
        String baseUrl = "https://pokeapi.co/api/v2/pokemon/";
        String url = baseUrl + pokemonName.toLowerCase();
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder(URI.create(url)).build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() == 200) {
                return new JSONObject(response.body());
            } else {
                System.out.println("Error: " + response.statusCode());
                return null;
            }

        }

    public static int getStat(String pokemon, String statName) {
        JSONArray statsArray = getPokemonData(pokemon).getJSONArray("stats");
        for (int i = 0; i < statsArray.length(); i++) {
            JSONObject stat = statsArray.getJSONObject(i);
            if (stat.getJSONObject("stat").getString("name").equals(statName)) {
                return stat.getInt("base_stat");
            }
        }
        return -1; // returns -1 if the stat is not found

    }

    public static int calculateTotalStats(String pokemon) {
        int hp = getStat(pokemon, "hp");
        int attack = getStat(pokemon, "attack");
        int defense = getStat(pokemon, "defense");
        int specialAttack = getStat(pokemon, "special-attack");
        // We can add more stats, but these are a good 4 to compare.
        int totalStats = hp + attack + defense + specialAttack;
        System.out.println("Total overall stats for " + pokemon + ": " + totalStats);
        System.out.println("------------------------------------");
        return totalStats;
    }

    public static void comparePokemon(String Pokemon1, String Pokemon2) {
        int totalStats1 = calculateTotalStats(Pokemon1);
        int totalStats2 = calculateTotalStats(Pokemon2);
        if (totalStats1 > totalStats2) {
            System.out.println(Pokemon1 + " has higher overall stats than " + Pokemon2);
        } else if (totalStats1 < totalStats2) {
            System.out.println(Pokemon2 + " has higher overall stats than " + Pokemon1);
        } else {
            System.out.println(Pokemon1 + " and " + Pokemon2 + " have equal overall stats.");
        }


    }

    public static void main(String[] args) throws IOException, InterruptedException {
        System.out.println("Welcome to the Pokemon Comparer!");
        System.out.println("Please enter the names of two Pokemon to compare their overall stats.");
        System.out.println("Enter the first Pokemon name:");
        Scanner scanner = new Scanner(System.in);
        String Pokemon1 = scanner.nextLine();
        System.out.println("Enter the second Pokemon name:");
        String Pokemon2 = scanner.nextLine();
        comparePokemon(Pokemon1, Pokemon2);
    }
}