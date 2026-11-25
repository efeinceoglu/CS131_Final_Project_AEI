package portfolio_management;

/**
 * Represents an Exchange Traded Fund (ETF) in the portfolio.
 * Inherits common asset properties from the Asset class and adds ETF-specific details.
 * 
 * @author efeinceoglu
 * @version 1.0
 */
public class ETF extends Asset {
	
	// Stores the market index this ETF follows and its yearly management fee percentage
	private String trackingIndex;
	private double expenseRatio;
	
	/**
	 * Creates a new ETF object with general asset details and ETF-specific fields.
	 * 
	 * @param tickerSymbol The symbol of the ETF (for example, "VOO" or "QQQ").
	 * @param currentPrice The current market price per share.
	 * @param sharesPurchased The number of shares owned.
	 * @param trackingIndex The index that the ETF tracks (for example, "S&P 500").
	 * @param expenseRatio The annual fee percentage charged by the fund.
	 */
	public ETF(String tickerSymbol, double currentPrice, double sharesPurchased, String trackingIndex, double expenseRatio) {
		
		
		super(tickerSymbol, currentPrice, sharesPurchased);
		this.trackingIndex = trackingIndex;
		this.expenseRatio = expenseRatio;
	}

	/**
	 * Calculates the total current value of this ETF holding.
	 * 
	 * @return The current price multiplied by the number of shares owned.
	 */
	@Override
	public double calculateMarketValue() {
		
		// Multiplies current share price by the number of owned shares
		return currentPrice * sharesPurchased;
		
	}
	
	/**
	 * Prints all ETF details, including ticker, shares, price, tracking index, expense ratio, and total value.
	 */
	@Override
	public void displayDetails() {
		
		// Displays all general asset information along with ETF-specific fields
		System.out.println("Ticker Symbol: " + tickerSymbol + "\nShares Purchased: " + sharesPurchased 
				+ "\nCurrent Price: " + currentPrice + "\nTracking Index: " + trackingIndex + "\nExpense Ratio: " 
				+ expenseRatio + "\nTotal Market Value: $" + calculateMarketValue());
		
	}
	
	/**
	 * Gets the index tracked by this ETF.
	 * 
	 * @return The tracking index name.
	 */
	public String getTrackingIndex() {
		
		return trackingIndex;
		
	}

	/**
	 * Updates the index tracked by this ETF.
	 * 
	 * @param trackingIndex The new tracking index name.
	 */
	public void setTrackingIndex(String trackingIndex) {
		
		this.trackingIndex = trackingIndex;
		
	}

	/**
	 * Gets the expense ratio of this ETF.
	 * 
	 * @return The expense ratio value.
	 */
	public double getExpenseRatio() {
		
		return expenseRatio;
		
	}

	/**
	 * Updates the expense ratio of this ETF.
	 * 
	 * @param expenseRatio The new expense ratio value.
	 */
	public void setExpenseRatio(double expenseRatio) {
		
		this.expenseRatio = expenseRatio;
		
	}
} 