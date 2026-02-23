public class InvestmentTracker {
    
    double principal;
    double interestRate;
    int years;

    public InvestmentTracker(double principal, double interestRate, int years) {
        this.principal = principal;
        this.interestRate = interestRate;
        this.years = years;
    }

    public double calculateTotal() {
        double base = 1 + interestRate;
        return principal * Math.pow(base, years);
    }

    public static void main(String[] args) {
        InvestmentTracker investment = new InvestmentTracker(1000.0, 0.05, 10);
        
        double finalTotal = investment.calculateTotal();
        
        System.out.println("Principal: $" + investment.principal);
        System.out.println("Interest Rate: " + (investment.interestRate * 100) + "%");
        System.out.println("Years: " + investment.years);
        System.out.println("Total after 10 years: $" + finalTotal);
    }
}