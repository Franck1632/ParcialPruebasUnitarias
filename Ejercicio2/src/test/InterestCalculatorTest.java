package test;

import model.InterestCalculator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class InterestCalculatorTest {
    @Test
    public void testCalculateCompound() {
        InterestCalculator item = new InterestCalculator();
        assertEquals(1100.0, item.calculateCompound(1000, 0.1, 1));
    }

    @Test
    public void testCalculateCompoundValoresGrandes() {
        InterestCalculator item = new InterestCalculator();
        assertEquals(1100000.0, item.calculateCompound(1000000, 0.1, 1));
    }

    @Test
    public void testCalculateCompoundNegativePrincipal() {
        InterestCalculator item = new InterestCalculator();
        assertThrows(IllegalArgumentException.class, () -> {
            item.calculateCompound(-1000, 0.1, 1);
        });
    }

    @Test
    public void testCalculateCompoundNegativeRate() {
        InterestCalculator item = new InterestCalculator();
        assertThrows(IllegalArgumentException.class, () -> {
            item.calculateCompound(1000, -0.1, 1);
        });
    }

    @Test
    public void testCalculateCompoundNegativeYears() {
        InterestCalculator item = new InterestCalculator();
        assertThrows(IllegalArgumentException.class, () -> {
            item.calculateCompound(1000, 0.1, -1);
        });
    }

    @Test
    public void TestMonthlyPayment() {
        InterestCalculator item = new InterestCalculator();
        assertEquals(1008.3333, item.monthlyPayment(1000, 0.1, 1), 0.0001);
    }

    @Test
    public void TestMonthlyPaymentNegativePrincipal() {
        InterestCalculator item = new InterestCalculator();
        assertThrows(IllegalArgumentException.class, () -> {
            item.monthlyPayment(-1000, 0.1, 1);
        });
    }

    @Test
    public void TestMonthlyPaymentNegativeRate() {
        InterestCalculator item = new InterestCalculator();
        assertThrows(IllegalArgumentException.class, () -> {
            item.monthlyPayment(1000, -0.1, 1);
        });
    }

    @Test
    public void TestMonthlyPaymentNegativeMonths() {
        InterestCalculator item = new InterestCalculator();
        assertThrows(IllegalArgumentException.class, () -> {
            item.monthlyPayment(1000, 0.1, -1);
        });
    }

    @Test
    public void TestMonthlyPaymentComparar() {
        InterestCalculator item = new InterestCalculator();
        double p1 = item.monthlyPayment(1000, 0.1, 1);
        double p6 = item.monthlyPayment(1000, 0.1, 6);
        assertTrue(p1 > 0);
        assertTrue(p6 > 0);
        assertTrue(p1 > p6);
    }

}
