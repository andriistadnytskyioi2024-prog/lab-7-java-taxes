package taxes.model;

public class Tax {
    private String type;
    private double income;
    private double taxAmount;

    public Tax(String type, double income, double taxAmount) {
        this.type = type;
        this.income = income;
        this.taxAmount = taxAmount;
    }

    public String getType() {
        return type;
    }

    public double getIncome() {
        return income;
    }

    public double getTaxAmount() {
        return taxAmount;
    }
}
