package test;

import model.InventoryItem;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class InventoryItemTest {
    @Test
    public void testConstructorAndGetters() {
        InventoryItem item = new InventoryItem("Camisa", 10, 100.0);
        assertEquals("Camisa", item.getName());
        assertEquals(10, item.getQuantity());
        assertEquals(100.0, item.getPrice(), 1e-9);
        assertTrue(item.getQuantity() >= 0, "Quantity cannot be negative");
        assertTrue(item.getPrice() >= 0, "Price cannot be negative");
    }

    @Test
    public void testAddStock() {
        InventoryItem item = new InventoryItem("Camisa", 10, 2000.0);
        item.addStock(5);
        assertEquals(15, item.getQuantity());
    }

    @Test
    public void testAddStockInvalid() {
        InventoryItem item = new InventoryItem("Camisa", 10, 2000.0);
        assertThrows(IllegalArgumentException.class, () -> item.addStock(0));
        assertThrows(IllegalArgumentException.class, () -> item.addStock(-1));
    }

    @Test
    public void testSell() {
        InventoryItem item = new InventoryItem("Camisa", 10, 2000.0);
        item.sell(5);
        assertEquals(5, item.getQuantity());
    }

    @Test
    public void testSellInvalid() {
        InventoryItem item = new InventoryItem("Camisa", 10, 2000.0);
        assertThrows(IllegalArgumentException.class, () -> item.sell(0));
        assertThrows(IllegalArgumentException.class, () -> item.sell(-1));
        assertThrows(IllegalStateException.class, () -> item.sell(11));
    }

    @Test
    public void testTotalValue() {
        InventoryItem item = new InventoryItem("Camisa", 10, 2000.0);
        assertEquals(20000.0, item.totalValue());
    }

    @Test
    public void testConstructorInvalid() {
        assertThrows(IllegalArgumentException.class, () -> new InventoryItem("Camisa", -1, 2000.0));
        assertThrows(IllegalArgumentException.class, () -> new InventoryItem("Camisa", 10, -2000.0));
    }

}
