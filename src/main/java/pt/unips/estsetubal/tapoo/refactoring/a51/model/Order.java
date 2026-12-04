package pt.unips.estsetubal.tapoo.refactoring.a51.model;

import java.util.List;
import java.util.Objects;

public record Order(String id, List<OrderLine> lines, CustomerType customerType) {

    public Order {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Order ID is required");
        }
        Objects.requireNonNull(lines, "lines");
        if (lines.isEmpty()) {
            throw new IllegalArgumentException("An order must contain at least one line");
        }
        lines = List.copyOf(lines);
        Objects.requireNonNull(customerType, "customerType");
    }
}
