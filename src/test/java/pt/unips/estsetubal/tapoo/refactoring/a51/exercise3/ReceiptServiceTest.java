package pt.unips.estsetubal.tapoo.refactoring.a51.exercise3;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptServiceTest {

    private final ReceiptService service = new ReceiptService();

    @Test
    void keepsPublicTotalLabelForPurchase() {
        assertEquals("Total (cents): 4300", service.totalLabel(4300));
    }

    @Test
    void keepsPublicTotalLabelForZero() {
        assertEquals("Total (cents): 0", service.totalLabel(0));
    }
}
