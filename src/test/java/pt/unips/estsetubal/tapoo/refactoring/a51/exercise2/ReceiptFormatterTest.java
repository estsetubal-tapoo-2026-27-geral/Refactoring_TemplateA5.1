package pt.unips.estsetubal.tapoo.refactoring.a51.exercise2;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;
import pt.unips.estsetubal.tapoo.refactoring.a51.model.CustomerType;
import pt.unips.estsetubal.tapoo.refactoring.a51.model.Order;
import pt.unips.estsetubal.tapoo.refactoring.a51.model.OrderLine;

class ReceiptFormatterTest {

    private final ReceiptFormatter formatter = new ReceiptFormatter();

    @Test
    void preservesScreenReceiptExactly() {
        Order order = order("O-42");
        assertEquals("=== RECEIPT ===\nOrder: O-42\nTotal (cents): 4300\n",
                formatter.formatForScreen(order, 4300));
    }

    @Test
    void preservesEmailReceiptExactly() {
        Order order = order("O-42");
        assertEquals("Subject: Your receipt\nOrder: O-42\nTotal (cents): 4300\nThank you for your order.\n",
                formatter.formatForEmail(order, 4300));
    }

    @Test
    void insertsOtherOrderIdsAndTotalsInBothFormats() {
        Order order = order("O-99");
        assertEquals("=== RECEIPT ===\nOrder: O-99\nTotal (cents): 1201\n",
                formatter.formatForScreen(order, 1201));
        assertEquals("Subject: Your receipt\nOrder: O-99\nTotal (cents): 1201\nThank you for your order.\n",
                formatter.formatForEmail(order, 1201));
    }

    private Order order(String id) {
        return new Order(id, List.of(new OrderLine(4000, 1)), CustomerType.REGULAR);
    }
}
