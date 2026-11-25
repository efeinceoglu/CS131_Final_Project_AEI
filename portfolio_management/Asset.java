package portfolio_management;

/**
 * Abstract base class for all financial assets in the portfolio.
 * Stores common properties like ticker symbol, current price, and number of shares,
 * and requires child classes (Stock and ETF) to implement value calculation and display methods.
 * 
 * @author efeinceoglu
 * @version 1.0
 */
public abstract class Asset {
	
	// Common fields shared by all child classes (Stock and ETF)
	protected String tickerSymbol;
	protected double currentPrice;
	protected double sharesPurchased;
	
	/**
	 * Initializes the common properties of a financial asset.
	 * 
	 * @param tickerSymbol The ticker symbol of the asset (for example, "AAPL" or "VOO").
	 * @param currentPrice The current market price per share.
	 * @param sharesPurchased The number of shares owned.
	 */
	public Asset(String tickerSymbol, double currentPrice, double sharesPurchased) {
		
		this.tickerSymbol = tickerSymbol;
		this.currentPrice = currentPrice;
		this.sharesPurchased = sharesPurchased;
		
	}
	
	/**
	 * Gets the ticker symbol of the asset.
	 * 
	 * @return The ticker symbol.
	 */
	public String getTickerSymbol() {
		
		return tickerSymbol;
		
	}

	/**
	 * Updates the ticker symbol of the asset.
	 * 
	 * @param tickerSymbol The new ticker symbol.
	 */
	public void setTickerSymbol(String tickerSymbol) {
		
		this.tickerSymbol = tickerSymbol;
		
	}

	/**
	 * Gets the current market price per share.
	 * 
	 * @return The current price.
	 */
	public double getCurrentPrice() {
		
		return currentPrice;
		
	}

	/**
	 * Updates the current market price per share.
	 * 
	 * @param currentPrice The new market price.
	 */
	public void setCurrentPrice(double currentPrice) {
		
		this.currentPrice = currentPrice;
		
	}

	/**
	 * Gets the number of shares owned.
	 * 
	 * @return The number of shares.
	 */
	public double getSharesPurchased() {
		
		return sharesPurchased;
		
	}

	/**
	 * Updates the number of shares owned.
	 * 
	 * @param sharesPurchased The new number of shares.
	 */
	public void setSharesPurchased(double sharesPurchased) {
		
		this.sharesPurchased = sharesPurchased;
		
	}
	
	/**
	 * Calculates the total current market value of the asset.
	 * Must be implemented by each child class.
	 * 
	 * @return The total market value as a double.
	 */
	public abstract double calculateMarketValue();
	
	/**
	 * Prints the specific details of the asset to the console.
	 * Must be implemented by each child class.
	 */
	public abstract void displayDetails();

}