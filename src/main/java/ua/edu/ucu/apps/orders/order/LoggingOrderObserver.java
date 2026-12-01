package ua.edu.ucu.apps.orders.order;

import java.io.PrintStream;
import java.util.Objects;

/** An observer of our own: writes one log line per status change. Order did not have to change for it. */
public class LoggingOrderObserver implements OrderObserver {
    private final PrintStream out;

    public LoggingOrderObserver() {
        this(System.out);
    }

    public LoggingOrderObserver(PrintStream out) {
        this.out = Objects.requireNonNull(out, "out");
    }

    @Override
    public void update(Order order, OrderStatus status) {
        out.printf("[order %d] %s (total %.2f)%n", order.getId(), status, order.calculateTotalPrice());
    }
}
