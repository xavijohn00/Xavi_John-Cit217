public class Stock {
    private String symbol;
    private String name;
    private double previousClosingPrice;
    private double currentPrice;

    public Stock(String symbol, String name) {
        this.symbol = symbol;
        this.name = name;
    }

    public Stock(Stock other) {
        this.symbol = other.symbol;
        this.name = other.name;
        this.currentPrice = other.currentPrice;
        this.previousClosingPrice = other.previousClosingPrice;
    }

    public void setPreviousClosingPrice(double price) {
        this.previousClosingPrice = price;
    }

    public void setCurrentPrice(double price) {
        this.currentPrice = price;
    }

    public double getChangePercent() {
        if (previousClosingPrice == 0) return 0.0;
        return ((currentPrice - previousClosingPrice) / previousClosingPrice) * 100;
    }

    @Override
    public String toString() {
        return "Stock [Symbol: " + symbol + "\n"  
        + "Name: " + name + "\n"  
        + "Previous Price: " + previousClosingPrice + "\n"  
        + "Current Price: " + currentPrice + "]";
    }
}