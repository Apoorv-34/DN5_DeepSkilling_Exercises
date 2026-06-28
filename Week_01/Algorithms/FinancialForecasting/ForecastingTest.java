public class ForecastingTest {
    public static void main(String[] args) {
        System.out.println("=== Flat Financial Forecasting Verification ===");

        double pv = 1000.0;
        double rate = 0.05;
        int periods = 10;

        System.out.println("Parameters: PV=$" + pv + ", Rate=" + (rate * 100) + "%, Periods=" + periods);

        double fvRecursive = FinancialForecasting.calculateFutureValueRecursive(pv, rate, periods);
        System.out.printf("Recursive Future Value: $%.2f\n", fvRecursive);

        double fvIterative = FinancialForecasting.calculateFutureValueIterative(pv, rate, periods);
        System.out.printf("Iterative Future Value: $%.2f\n", fvIterative);

        double fvFormula = FinancialForecasting.calculateFutureValueFormula(pv, rate, periods);
        System.out.printf("Formula Future Value: $%.2f\n", fvFormula);

        System.out.println("\n=== End of Verification ===");
    }
}
