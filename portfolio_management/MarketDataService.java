package portfolio_management;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

/**
 * This class gets live stock and ETF prices from Yahoo Finance.
 * It uses basic Java HTTP tools to connect to the website and read the price.
 * 
 * @author efeinceoglu
 * @version 1.0
 */
public class MarketDataService {

	/**
	 * Connects to Yahoo Finance and gets the current price for a given ticker symbol.
	 * It reads the text response from the website and finds the market price inside it.
	 * 
	 * @param ticker The symbol of the stock or ETF (for example, "AAPL" or "VOO").
	 * @return The live price as a double, or -1.0 if the symbol is wrong or there is a connection error.
	 */
	public static double getLivePrice(String ticker) {
		
		// Creates the Yahoo Finance API link by adding the ticker symbol at the end
		String url = "https://query1.finance.yahoo.com/v8/finance/chart/" + ticker;
		
		try {
			// Creates an HTTP client to send a request over the internet
			HttpClient client = HttpClient.newHttpClient();
			
			// Builds the request and adds a User-Agent header so Yahoo thinks it is a normal browser
			HttpRequest request = HttpRequest.newBuilder()
					.uri(URI.create(url))
					.header("User-Agent", "Mozilla/5.0")
					.build();
			
			// Sends the request to Yahoo Finance and saves the response as a long String
			HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
			String responseBody = response.body();
			
			// Looks for the "regularMarketPrice" keyword inside the response text
			String searchKey = "\"regularMarketPrice\":";
			int startIndex = responseBody.indexOf(searchKey);
			
			// If the keyword is found, cuts out the price number and converts it to a double
			if (startIndex != -1) {
				startIndex = startIndex + searchKey.length();
				int endIndex = responseBody.indexOf(",", startIndex);
				
				// If there is no comma after the price, finds the closing curly bracket instead
				if (endIndex == -1) {
					endIndex = responseBody.indexOf("}", startIndex);
				}

				String priceString = responseBody.substring(startIndex, endIndex).trim();
				return Double.parseDouble(priceString);
			}

		// Catches any internet, connection, or number conversion errors so the program does not crash
		} catch (IOException | InterruptedException | NumberFormatException error) {
			System.out.println("Could not fetch live price for " + ticker + ". Error: " + error.getMessage());
		}

		// Returns -1.0 if the ticker was not found or there was a connection issue
		return -1.0;
	}
}