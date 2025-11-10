public class Country implements Comparable<Country> {
    private String name;
    private double healthExpenditure;
    private double income;
    private double inflation;
    private double lifeExpectancy;

    public Country(String name, double healthExpenditure, double income,
                   double inflation, double lifeExpectancy) {
        this.name = name;
        this.healthExpenditure = healthExpenditure;
        this.income = income;
        this.inflation = inflation;
        this.lifeExpectancy = lifeExpectancy;
    }

    // Геттеры
    public String getName() { return name; }
    public double getHealthExpenditure() { return healthExpenditure; }
    public double getIncome() { return income; }
    public double getInflation() { return inflation; }
    public double getLifeExpectancy() { return lifeExpectancy; }

    @Override
    public String toString() {
        return String.format("%-15s | Здравоохранение: %-8.2f | Доход: %-8.2f | Инфляция: %-6.2f | Прод. жизни: %.2f",
                name, healthExpenditure, income, inflation, lifeExpectancy);
    }

    @Override
    public int compareTo(Country other) {
        return this.name.compareTo(other.name);
    }
}