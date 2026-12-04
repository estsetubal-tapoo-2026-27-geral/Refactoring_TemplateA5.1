package pt.unips.estsetubal.tapoo.refactoring.a51.exercise1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;
import pt.unips.estsetubal.tapoo.refactoring.a51.model.CustomerType;
import pt.unips.estsetubal.tapoo.refactoring.a51.model.Order;
import pt.unips.estsetubal.tapoo.refactoring.a51.model.OrderLine;

class CheckoutServiceTest {

    private final CheckoutService service = new CheckoutService();

    @Test
    void regularOrderBelowFreeShippingThreshold() {
        assertEquals(4300, service.calculateTotalInCents(order(4000, CustomerType.REGULAR)));
    }

    @Test
    void vipOrderBelowFreeShippingThreshold() {
        assertEquals(3900, service.calculateTotalInCents(order(4000, CustomerType.VIP)));
    }

    @Test
    void regularOrderAtFreeShippingThreshold() {
        assertEquals(5000, service.calculateTotalInCents(order(5000, CustomerType.REGULAR)));
    }

    @Test
    void vipOrderAtOriginalThresholdStillPaysShipping() {
        assertEquals(4800, service.calculateTotalInCents(order(5000, CustomerType.VIP)));
    }

    @Test
    void vipOrderAboveDiscountedThresholdGetsFreeShipping() {
        assertEquals(5400, service.calculateTotalInCents(order(6000, CustomerType.VIP)));
    }

    @Test
    void sumsPricesAndQuantitiesAcrossLines() {
        Order order = new Order("O-42", List.of(new OrderLine(700, 2), new OrderLine(300, 2)), CustomerType.REGULAR);
        assertEquals(2300, service.calculateTotalInCents(order));
    }

    @Test
    void integerDivisionTruncatesVipDiscountToCents() {
        assertEquals(1201, service.calculateTotalInCents(order(1001, CustomerType.VIP)));
    }

    private Order order(int subtotalInCents, CustomerType type) {
        return new Order("O-42", List.of(new OrderLine(subtotalInCents, 1)), type);
    }
}
