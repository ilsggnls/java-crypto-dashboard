

/**
 * Represents a Cryptocurrency object mapped from the API response.
 * Uses Java Records for immutability and conciseness.
 */
public record CryptoCoin(
    String id,
    String symbol,
    String name,
    double current_price,
    double price_change_percentage_24h
) {}