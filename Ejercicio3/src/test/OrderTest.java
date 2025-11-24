package test;

import model.ExpressOrder;
import model.Order;
import model.StandardOrder;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class OrderTest {

    Order[] orders = new Order[] { 
        new StandardOrder("Customer", 100), 
        new ExpressOrder("Customer", 100, 100),
        new ExpressOrder("Customer", 100, 100),
        new StandardOrder("Customew", 100)
    };

    @Test
    public void testCalculateTotalExpressOrder() {
        Order order = orders[2];
        assertEquals(205, order.calculateTotal());
    }

    @Test
    public void testCalculateTotalStandarOrder() {
        Order order = orders[0];
        assertEquals(105, order.calculateTotal());
    }

    @Test
    public void testAmountNegative() {
        assertThrows(IllegalArgumentException.class, () -> new StandardOrder("Customer", -100));
        assertThrows(IllegalArgumentException.class, () -> new ExpressOrder("Customer", -100, 100));
    }

    @Test
    void testExpressFreeNegative() {
        assertThrows(IllegalArgumentException.class, () -> new ExpressOrder("Customer", 100, -100));

    }

    @Test
    public void testComparar() {
        Order order1 = orders[2];
        Order order2 = orders[0];
        assertNotEquals(order1.calculateTotal(), order2.calculateTotal());
    }

    @Test
    public void testCompararSrandarOrder() {
        Order order = orders[0];
        Order order1 = orders[3];
        assertEquals(order.calculateTotal(), order1.calculateTotal());

    }

}
