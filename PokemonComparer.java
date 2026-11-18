import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import org.json.JSONObject;

public class PokemonComparer {

    public static JSONObject getPokemonData(String pokemonName) {
        return null;
    }

    public static int getStat(JSONObject pokemon, String statName){
        return 0;
    }

    public static int calculateTotalStats(JSONObject pokemon){
        return 0;
    }

    public static void comparePokemon(JSONObject pokemon1, JSONObject pokemon2){

    }

    public static void main(String[] args) throws IOException, InterruptedException {
        String url = "https://pokeapi.co/api/v2/pokemon/ditto";
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder(URI.create(url)).build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println(response.body());
    }
}