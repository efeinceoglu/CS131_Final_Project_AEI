# Financial Portfolio Management Tool (CS131 Final Project)

A console-based financial portfolio management and market simulation application written in Java using object-oriented programming principles and live Yahoo Finance market data.

## Features
- Validates starting cash balance input.
- Buys and sells **Stock** and **ETF** assets using live prices fetched via `MarketDataService`.
- Calculates total portfolio value and displays portfolio summaries.
- Supports offline daily market simulation (`-5%` to `+5%` price fluctuation) and console screen clearing for Command Prompt execution.

## Project Structure
- `portfolio_management/Application.java` – Main console menu, input handling, and screen-clearing helper.
- `portfolio_management/Asset.java` – Abstract base class for shared asset attributes and abstract methods.
- `portfolio_management/Stock.java` – Stock subclass with company name and dividend yield.
- `portfolio_management/ETF.java` – ETF subclass with tracking index and expense ratio.
- `portfolio_management/Portfolio.java` – Manages cash balance and an `ArrayList<Asset>` collection polymorphically.
- `portfolio_management/MarketDataService.java` – Fetches live market prices from Yahoo Finance.
- `presentation/Ahmet Efe Inceoglu  CS131.pptx` – Presentation slides.
- `presentation/Final Project UML Diagram.pdf` – UML class diagram.

## How to Run (Command Prompt)
1. Compile/save the project in Eclipse so `.class` files are up to date.
2. Open **Command Prompt** and navigate to the project directory:
   ```cmd
   cd C:\Users\efein\eclipse-workspace\FINAL_PROJECT_AEI
