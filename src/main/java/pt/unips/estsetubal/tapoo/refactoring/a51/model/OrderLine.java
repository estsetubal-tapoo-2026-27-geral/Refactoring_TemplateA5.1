package pt.unips.estsetubal.tapoo.refactoring.a51.model;

public record OrderLine(int unitPriceInCents, int quantity) {

    public OrderLine {
        if (unitPriceInCents < 0) {
            throw new IllegalArgumentException("Unit price cannot be negative");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
    }
}
