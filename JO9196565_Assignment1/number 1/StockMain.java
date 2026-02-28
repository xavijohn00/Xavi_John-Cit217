public class StockMain {
    public static void main(String[] args) {
        Stock oracle = new Stock("ORCL", "Oracle Corporation");

        oracle.setPreviousClosingPrice(34.5);
        oracle.setCurrentPrice(34.35);

        System.out.println("Price Change Percentage: " + oracle.getChangePercent() + "%");

        System.out.println("\nFull Details:");
        System.out.println(oracle);
    }
}