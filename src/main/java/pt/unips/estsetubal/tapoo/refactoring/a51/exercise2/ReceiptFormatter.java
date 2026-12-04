package pt.unips.estsetubal.tapoo.refactoring.a51.exercise2;

import java.util.Objects;
import pt.unips.estsetubal.tapoo.refactoring.a51.model.Order;

/** Contains duplicated receipt details for the second exercise. */
public class ReceiptFormatter {

    public String formatForScreen(Order order, int totalInCents) {
        Objects.requireNonNull(order, "order");
        return "=== RECEIPT ===\n"
                + "Order: " + order.id() + "\n"
                + "Total (cents): " + totalInCents + "\n";
    }

    public String formatForEmail(Order order, int totalInCents) {
        Objects.requireNonNull(order, "order");
        return "Subject: Your receipt\n"
                + "Order: " + order.id() + "\n"
                + "Total (cents): " + totalInCents + "\n"
                + "Thank you for your order.\n";
    }
}
