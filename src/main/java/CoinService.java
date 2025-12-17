

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.lang.reflect.Type;

public class CoinService {

  // Toggle this to false to fetch real data from CoinGecko
  private static final boolean DEMO_MODE = true;

  private static final String API_URL =
      "https://api.coingecko.com/api/v3/coins/markets?vs_currency=usd&ids=bitcoin,ethereum,cardano&order=market_cap_desc";

  private final HttpClient client;
  private final Gson gson;

  public CoinService() {
    this.client = HttpClient.newHttpClient();
    this.gson = new Gson();
  }

  /**
   * Fetches cryptocurrency data asynchronously.
   */
  public CompletableFuture<List<CryptoCoin>> getPrices() {
    if (DEMO_MODE) {
      System.out.println("Using Mock/Demo data...");
      return CompletableFuture.completedFuture(getMockData());
    }

    HttpRequest request = HttpRequest.newBuilder()
        .uri(URI.create(API_URL))
        .header("Accept", "application/json")
        .GET()
        .build();

    return client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
        .thenApply(response -> {
          if (response.statusCode() != 200) {
            throw new RuntimeException("API Error: " + response.statusCode());
          }
          return response.body();
        })
        .thenApply(this::parseJson);
  }

  private List<CryptoCoin> parseJson(String jsonBody) {
    try {
      Type listType = new TypeToken<List<CryptoCoin>>(){}.getType();
      return gson.fromJson(jsonBody, listType);
    } catch (Exception e) {
      throw new RuntimeException("Failed to parse JSON response.");
    }
  }

  private List<CryptoCoin> getMockData() {
    return List.of(
        new CryptoCoin("bitcoin", "btc", "Bitcoin", 65230.50, 2.45),
        new CryptoCoin("ethereum", "eth", "Ethereum", 3450.10, -1.20),
        new CryptoCoin("cardano", "ada", "Cardano", 0.45, 5.60),
        new CryptoCoin("solana", "sol", "Solana", 145.20, 12.30)
    );
  }
}