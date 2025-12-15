package taxes;

import taxes.system.TaxProcessingSystem;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TaxProcessingSystem system = new TaxProcessingSystem();

        while (true) {
            MenuInvoker.printMenu();
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Тип (SALARY/AUTHOR/FOREIGN/GIFT): ");
                String type = sc.next();
                System.out.print("Дохід: ");
                double income = sc.nextDouble();
                system.addTax(TaxProcessingSystem.createTax(type, income));
            }

            if (choice == 2) {
                System.out.println("Сума податків: " + system.calculateTotalTax());
            }

            if (choice == 3) {
                system.sortByTaxAmount();
                System.out.println("Відсортовано");
            }

            if (choice == 4) {
                break;
            }
        }
    }
}
