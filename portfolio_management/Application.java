package portfolio_management;

import java.util.Scanner;

/**
 * Main application class for the Financial Portfolio Management Tool.
 * Handles user interaction through a console menu to buy, sell, and track assets.
 *
 * @author efeinceoglu
 * @version 1.0
 */
public class Application {

	/**
	 * Clears the Command Prompt screen and moves the cursor to the top-left corner.
	 * Note: Works in a standard terminal/Command Prompt, not in Eclipse's Console view.
	 */
	public static void clear() {
		System.out.print("\033[H\033[2J\033[3J");
		System.out.flush();
	}

	/**
	 * Pauses until the user presses Enter so output remains readable before clearing.
	 */
	private static void pauseForEnter(Scanner scnr) {
		System.out.println("\nPress Enter to continue...");
		scnr.nextLine();
	}

	/**
	 * Entry point of the program. Runs the main menu loop until the user chooses to exit.
	 *
	 * @param args Command line arguments (not used).
	 */
	public static void main(String[] args) {

		// Creates a Scanner to read user input and asks for the starting cash balance
		Scanner scnr = new Scanner(System.in);

		clear();
		System.out.println("----------Welcome to Portfolio Management Tool! ----------\n\nEnter your starting balance: ");

		double userBalance = scnr.nextDouble();

		// Keeps asking until the user enters a positive balance greater than 0
		while (userBalance <= 0) {
			System.out.println("Invalid Entry; Balance cannot be below 0!");
			userBalance = scnr.nextDouble();
		}
		scnr.nextLine();

		// Creates the user's Portfolio object with the valid starting balance
		Portfolio UsersPortfolio = new Portfolio(userBalance);

		int choice = 0;

		// Main menu loop that keeps running until the user selects 7 to exit
		while (choice != 7) {

			clear();
			System.out.println("\n1. Buy Stock\n"
					+ "2. Buy ETF\n"
					+ "3. Sell Asset\n"
					+ "4. View Portfolio Summary\n"
					+ "5. Update Live Prices (Yahoo Finance)\n"
					+ "6. Simulate Market Day\n"
					+ "7. Exit");

			// Reads the user's menu choice and clears the leftover newline character
			choice = scnr.nextInt();
			scnr.nextLine();

			switch (choice) {

			// Case 1: Gets stock details from the user, fetches the live price from Yahoo Finance, and buys the stock
			case 1:

				System.out.println("Please Enter Ticker Symbol of the Company;");
				String ticker = scnr.nextLine().toUpperCase();

				System.out.println("Please Enter Company Name;");
				String companyName = scnr.nextLine();

				System.out.println("Please Enter Number of Shares Owned (1.23, 3.50 etc.);");
				double shares = scnr.nextDouble();

				System.out.println("Please Enter Dividend Yield;");
				double divYield = scnr.nextDouble();
				scnr.nextLine();

				// Fetches the live market price for the given stock ticker
				double livePrice = MarketDataService.getLivePrice(ticker);

				// Checks if the price is valid, creates a Stock object, and adds it to the portfolio if cash is enough
				if (livePrice > 0) {

					Asset newStock = new Stock(ticker, livePrice, shares, companyName, divYield);

					if (UsersPortfolio.buyAsset(newStock)) {

						System.out.println("Successfully bought " + shares + " shares of " + ticker + " at $" + livePrice);

					}
					else {

						System.out.println("You do not have a sufficient balance to complete this purchase.");

					}
				}
				else {
					System.out.println("Invalid ticker symbol or live market data is currently unavailable.");
				}
				pauseForEnter(scnr);
				break;

			// Case 2: Gets ETF details from the user, fetches the live price from Yahoo Finance, and buys the ETF
			case 2:

				System.out.println("Please Enter Ticker Symbol of the ETF;");
				String etfTicker = scnr.nextLine().toUpperCase();

				System.out.println("Please Enter Index Tracked (e.g., S&P 500);");
				String indexTracked = scnr.nextLine();

				System.out.println("Please Enter Number of Shares Owned (1.23, 3.50 etc.);");
				double etfShares = scnr.nextDouble();

				System.out.println("Please Enter Expense Ratio;");
				double expenseRatio = scnr.nextDouble();
				scnr.nextLine();

				// Fetches the live market price for the given ETF ticker
				double etfLivePrice = MarketDataService.getLivePrice(etfTicker);

				// Checks if the price is valid, creates an ETF object, and adds it to the portfolio if cash is enough
				if (etfLivePrice > 0) {
					Asset newETF = new ETF(etfTicker, etfLivePrice, etfShares, indexTracked, expenseRatio);

					if (UsersPortfolio.buyAsset(newETF)) {
						System.out.println("Successfully bought " + etfShares + " shares of " + etfTicker + " at $" + etfLivePrice);
					}
					else {
						System.out.println("Insufficient cash balance to complete this purchase.");
					}
				}
				else {
					System.out.println("Invalid ticker symbol or live market data is currently unavailable.");
				}
				pauseForEnter(scnr);
				break;

			// Case 3: Asks for a ticker symbol and sells that asset from the portfolio if it exists
			case 3:

				System.out.println("Please Enter Ticker Symbol of the Asset to Sell;");
				String sellTicker = scnr.nextLine().toUpperCase();

				if (UsersPortfolio.sellAsset(sellTicker)) {

					System.out.println("Successfully sold " + sellTicker + ".");

				}
				else {

					System.out.println("Asset not found in your portfolio.");

				}
				pauseForEnter(scnr);
				break;

			// Case 4: Prints all owned assets, remaining cash, and total portfolio value
			case 4:

				UsersPortfolio.displayPortfolioSummary();
				pauseForEnter(scnr);
				break;

			// Case 5: Connects to Yahoo Finance and updates all owned assets with live market prices
			case 5:

				System.out.println("Fetching live market prices from Yahoo Finance...");
				UsersPortfolio.updatePricesFromMarket();
				pauseForEnter(scnr);
				break;

			// Case 6: Simulates random daily price changes for testing when markets are closed
			case 6:

				System.out.println("Simulating one market day...");
				UsersPortfolio.simulateMarketDay();
				pauseForEnter(scnr);
				break;

			// Case 7: Prints a goodbye message and ends the loop
			case 7:

				System.out.println("Exiting Portfolio Management Tool. Goodbye!");

				break;

			// Handles any menu number outside 1-7
			default:
				System.out.println("Invalid choice. Please enter a number between 1 and 7.");
				pauseForEnter(scnr);
				break;
			}
		}

		scnr.close();
	}
}