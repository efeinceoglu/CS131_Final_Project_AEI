package portfolio_management;

import java.util.ArrayList;

/**
 * This class manages the user's cash balance and a list of owned financial assets (Stocks and ETFs).
 * It handles buying, selling, calculating total portfolio value, and updating market prices.
 * 
 * @author efeinceoglu
 * @version 1.0
 */
public class Portfolio {
	
	// Stores the user's available cash and an ArrayList that holds both Stock and ETF objects
	private double cashBalance;
	private ArrayList<Asset> assets;
	
	/**
	 * Creates a new Portfolio with a starting cash balance and an empty list of assets.
	 * 
	 * @param cashBalance The initial amount of cash in the portfolio.
	 */
	public Portfolio(double cashBalance) {
		
		this.cashBalance = cashBalance;
		assets = new ArrayList<>();
		
	}
	
	/**
	 * Buys an asset if the user has enough cash balance.
	 * Subtracts the total market value of the asset from cash and adds it to the list.
	 * 
	 * @param asset The Stock or ETF object to buy.
	 * @return true if the purchase succeeds, or false if there is not enough cash.
	 */
	public boolean buyAsset(Asset asset) {
		
		// Checks if the user has enough cash to cover the total cost of the asset
		if (cashBalance >= asset.calculateMarketValue()) {
			
			// Subtracts the cost from the cash balance and adds the asset to the portfolio list
			cashBalance = cashBalance - asset.calculateMarketValue();
			assets.add(asset);
			
			return true;
		}
		
		else {
			
			return false;
		}
	}
	
	/**
	 * Finds an asset by its ticker symbol, sells it at its current market value, and removes it from the list.
	 * 
	 * @param ticker The ticker symbol of the asset to sell.
	 * @return true if the asset was found and sold, or false if it is not in the portfolio.
	 */
	public boolean sellAsset(String ticker) {

		// Loops through the assets list to find a matching ticker symbol
		for (int i = 0; i < assets.size(); i++) {
			
			if (assets.get(i).getTickerSymbol().equals(ticker)) {
				
				// Adds the asset's current market value back to cash and removes it from the list
				cashBalance = cashBalance + assets.get(i).calculateMarketValue();
				assets.remove(i);
				
				return true;
			}
		}
		return false;
	}
	
	/**
	 * Calculates the total value of the portfolio by adding remaining cash and all owned assets.
	 * 
	 * @return The total portfolio value as a double.
	 */
	public double calculateTotalPortfolioValue() {
		double yourMoney = cashBalance;
		
		// Loops through each asset and adds its current market value to the total
		for (int i = 0; i < assets.size(); i++) {
			
			yourMoney = yourMoney + assets.get(i).calculateMarketValue();
			
		}
		return yourMoney;
	}
	
	/**
	 * Prints the total portfolio value, cash balance, and details for every owned asset.
	 */
	public void displayPortfolioSummary() {
		
		System.out.println("----- CURRENT PORTFOLIO SUMMARY -----\n");
		System.out.println("Total Portfolio Value: " + calculateTotalPortfolioValue() + "\n");
		System.out.println("Cash Balance: $" + cashBalance);
		System.out.println("Remaining Stocks/ETF's: \n");
		
		// Checks if the portfolio is empty; otherwise prints details of each asset
		if (assets.size() == 0) {
			
			System.out.println("No assets currently owned.\n");
			
		}
		else {
			
			for (int i = 0; i < assets.size(); i++) {
				
				assets.get(i).displayDetails();
				System.out.println("---------------");
				
			}
		}
	}
	
	/**
	 * Simulates one market day by randomly changing each asset's price between -5% and +5%.
	 */
	public void simulateMarketDay() {
		
		System.out.println("\n>>> Simulating 1 market day (w/ Random fluctuation between -%5 and %5)...");
		
		// Loops through all assets and applies a random percentage change to their current price
		for (int i = 0; i < assets.size(); i++) {
			
			Asset asset1 = assets.get(i);
			
			double changePercent = (Math.random() * 0.10) - 0.05;
			double oldPrice = asset1.getCurrentPrice();
			double newPrice = oldPrice * (1 + changePercent);
			
			asset1.setCurrentPrice(newPrice);
			
		}
	}
	
	/**
	 * Connects to Yahoo Finance and updates the current price of every asset in the portfolio.
	 */
	public void updatePricesFromMarket() {
		System.out.println("\n>>> Getting live prices from Yahoo Finance API...");
		
		// Loops through all assets and fetches the latest price using MarketDataService
		for (int i = 0; i < assets.size(); i++) {
			
			Asset asset = assets.get(i);
			double livePrice = MarketDataService.getLivePrice(asset.getTickerSymbol());
			
			// Updates the price if the API call succeeds; keeps the old price if it fails
			if (livePrice > 0) {
				
				asset.setCurrentPrice(livePrice);
				System.out.println("Price of " + asset.getTickerSymbol() + " Updated to: $" + livePrice);
			}
			
			else {
				
				System.out.println("Could not update " + asset.getTickerSymbol() + " (keeping current price).");
				
			}
		}
	}
}