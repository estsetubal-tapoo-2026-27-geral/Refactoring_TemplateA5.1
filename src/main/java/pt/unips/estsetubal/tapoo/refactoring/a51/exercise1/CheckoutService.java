package pt.unips.estsetubal.tapoo.refactoring.a51.exercise1;

import java.util.Objects;
import pt.unips.estsetubal.tapoo.refactoring.a51.model.CustomerType;
import pt.unips.estsetubal.tapoo.refactoring.a51.model.Order;
import pt.unips.estsetubal.tapoo.refactoring.a51.model.OrderLine;

/**
 * Calculates checkout totals using the rules supplied with the exercise.
 * The calculations are intentionally kept together for students to refactor.
 */
public class CheckoutService {

    public int calculateTotalInCents(Order order) {
        Objects.requireNonNull(order, "order");

        int subtotal = 0;
        for (OrderLine line : order.lines()) {
            int lineAmount = line.unitPriceInCents() * line.quantity();
            subtotal += lineAmount;
        }

        int discount = 0;
        if (order.customerType() == CustomerType.VIP) {
            discount = subtotal * 10 / 100;
        }

        int amountAfterDiscount = subtotal - discount;

        int shipping = 0;
        if (amountAfterDiscount < 5000) {
            shipping = 300;
        }

        int total = amountAfterDiscount + shipping;
        return total;
    }
}
