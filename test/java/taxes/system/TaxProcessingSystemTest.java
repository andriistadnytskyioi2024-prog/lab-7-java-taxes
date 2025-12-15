package taxes.system;

import taxes.model.Tax;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TaxProcessingSystemTest {

    @Test
    void testTotalTax() {
        TaxProcessingSystem system = new TaxProcessingSystem();
        system.addTax(new Tax("SALARY", 100000, 18000));
        system.addTax(new Tax("FOREIGN", 50000, 9000));

        assertEquals(27000, system.calculateTotalTax());
    }

    @Test
    void testSorting() {
        TaxProcessingSystem system = new TaxProcessingSystem();
        system.addTax(new Tax("SALARY", 100000, 18000));
        system.addTax(new Tax("GIFT", 20000, 0));

        system.sortByTaxAmount();

        assertEquals(0, system.getTaxes().get(0).getTaxAmount());
    }

    @Test
    void testFindInRange() {
        TaxProcessingSystem system = new TaxProcessingSystem();
        system.addTax(new Tax("SALARY", 100000, 18000));
        system.addTax(new Tax("AUTHOR", 40000, 6000));

        assertEquals(1, system.findTaxesInRange(5000, 7000).size());
    }
}