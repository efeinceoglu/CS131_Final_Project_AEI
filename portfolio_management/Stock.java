package portfolio_management;

/**
 * Represents an individual company stock in the portfolio.
 * Inherits common asset properties from the Asset class and adds stock-specific details.
 * 
 * @author efeinceoglu
 * @version 1.0
 */
public class Stock extends Asset {

	// Stores the company name and the annual dividend yield percentage for this stock
	private String companyName;
	private double dividendYield;
	
	/**
	 * Creates a new Stock object with general asset details and stock-specific fields.
	 * 
	 * @param tickerSymbol The ticker symbol of the company (for example, "AAPL" or "NVDA").
	 * @param currentPrice The current market price per share.
	 * @param sharesPurchased The number of shares owned.
	 * @param companyName The full name of the company.
	 * @param dividendYield The annual dividend percentage paid by the stock.
	 */
	public Stock(String tickerSymbol, double currentPrice, double sharesPurchased, String companyName, double dividendYield) {
		
		// Sends the common fields to the parent Asset constructor
		super(tickerSymbol, currentPrice, sharesPurchased);
		this.companyName = companyName;
		this.dividendYield = dividendYield;
		
	}
	
	/**
	 * Calculates the total current value of this stock holding.
	 * 
	 * @return The current price multiplied by the number of shares owned.
	 */
	@Override
	public double calculateMarketValue() {
		
		// Multiplies current share price by the number of owned shares
		return currentPrice * sharesPurchased;
		
	}
	
	/**
	 * Prints all stock details, including ticker, company name, shares, price, dividend yield, and total value.
	 */
	@Override
	public void displayDetails() {
		
		// Displays all general asset information along with stock-specific fields
		System.out.println("Ticker Symbol: " + tickerSymbol + "\nCompany Name: " + companyName 
				+ "\nShares Purchased: " + sharesPurchased + "\nCurrent Price: " + currentPrice 
				+ "\nDividend Yield: " + dividendYield + "\nTotal Market Value: $" + calculateMarketValue());
		
	}

	/**
	 * Gets the name of the company.
	 * 
	 * @return The company name.
	 */
	public String getCompanyName() {
		
		return companyName;
		
	}

	/**
	 * Updates the name of the company.
	 * 
	 * @param companyName The new company name.
	 */
	public void setCompanyName(String companyName) {
		
		this.companyName = companyName;
		
	}

	/**
	 * Gets the dividend yield of this stock.
	 * 
	 * @return The dividend yield value.
	 */
	public double getDividendYield() {
		
		return dividendYield;
		
	}

	/**
	 * Updates the dividend yield of this stock.
	 * 
	 * @param dividendYield The new dividend yield value.
	 */
	public void setDividendYield(double dividendYield) {
		
		this.dividendYield = dividendYield;
		
	}
	
}