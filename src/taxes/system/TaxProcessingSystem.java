package taxes.system;

import taxes.model.Tax;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class TaxProcessingSystem {

    private final List<Tax> taxes = new ArrayList<>();
    private static final Logger logger = LoggerConfig.getLogger();

    // Додавання податку
    public void addTax(Tax tax) {
        taxes.add(tax);
        logger.info("Додано податок: " + tax.getType() +
                ", дохід=" + tax.getIncome() +
                ", сума податку=" + tax.getTaxAmount());
    }

    // Загальна сума податків
    public double calculateTotalTax() {
        double sum = taxes.stream()
                .mapToDouble(Tax::getTaxAmount)
                .sum();

        logger.info("Обчислено загальну суму податків: " + sum);
        return sum;
    }

    // Сортування за сумою податку
    public void sortByTaxAmount() {
        taxes.sort(Comparator.comparingDouble(Tax::getTaxAmount));
        logger.info("Податки відсортовано за сумою");
    }

    // Пошук податків у діапазоні
    public List<Tax> findTaxesInRange(double min, double max) {
        logger.info("Пошук податків у діапазоні [" + min + "; " + max + "]");

        List<Tax> result = taxes.stream()
                .filter(t -> t.getTaxAmount() >= min && t.getTaxAmount() <= max)
                .toList();

        logger.info("Знайдено податків: " + result.size());
        return result;
    }

    public List<Tax> getTaxes() {
        return taxes;
    }

    // Створення податку
    public static Tax createTax(String type, double income) {
        try {
            double tax = switch (type) {
                case "SALARY" -> income * 0.18;
                case "AUTHOR" -> income * 0.15;
                case "FOREIGN" -> income * 0.18;
                case "GIFT" -> 0;
                default -> throw new IllegalArgumentException("Невідомий тип податку: " + type);
            };

            logger.info("Створено податок типу " + type + " з доходом " + income);
            return new Tax(type, income, tax);

        } catch (Exception e) {
            logger.log(Level.SEVERE, "КРИТИЧНА ПОМИЛКА: " + e.getMessage(), e);
            sendEmailToAdmin(e.getMessage());
            throw e;
        }
    }

    // Імітація email
    private static void sendEmailToAdmin(String message) {
        System.out.println("EMAIL TO ADMIN: " + message);
    }
}
