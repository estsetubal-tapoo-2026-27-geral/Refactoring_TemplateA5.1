package pt.unips.estsetubal.tapoo.refactoring.a51;

import java.util.List;
import pt.unips.estsetubal.tapoo.refactoring.a51.exercise1.CheckoutService;
import pt.unips.estsetubal.tapoo.refactoring.a51.exercise2.ReceiptFormatter;
import pt.unips.estsetubal.tapoo.refactoring.a51.exercise3.ReceiptService;
import pt.unips.estsetubal.tapoo.refactoring.a51.model.CustomerType;
import pt.unips.estsetubal.tapoo.refactoring.a51.model.Order;
import pt.unips.estsetubal.tapoo.refactoring.a51.model.OrderLine;

public final class Main {

    private Main() {
    }

    public static void main(String[] args) {
        Order order = new Order("O-42", List.of(new OrderLine(2000, 2)), CustomerType.REGULAR);
        int total = new CheckoutService().calculateTotalInCents(order);
        ReceiptFormatter formatter = new ReceiptFormatter();

        System.out.println("Checkout total (cents): " + total);
        System.out.print(formatter.formatForScreen(order, total));
        System.out.print(formatter.formatForEmail(order, total));
        System.out.println(new ReceiptService().totalLabel(total));
    }
}
