package pt.unips.estsetubal.tapoo.refactoring.a51.exercise3;

/** Contains an unnecessary private indirection for the third exercise. */
public class ReceiptService {

    public String totalLabel(int totalInCents) {
        return "Total (cents): " + asText(totalInCents);
    }

    private String asText(int value) {
        return Integer.toString(value);
    }
}
