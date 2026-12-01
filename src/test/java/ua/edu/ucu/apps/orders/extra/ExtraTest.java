package ua.edu.ucu.apps.orders.extra;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;
import ua.edu.ucu.apps.orders.delivery.PostDeliveryStrategy;
import ua.edu.ucu.apps.orders.mail.Client;
import ua.edu.ucu.apps.orders.mail.MailTemplate;
import ua.edu.ucu.apps.orders.mail.Sex;
import ua.edu.ucu.apps.orders.order.Item;
import ua.edu.ucu.apps.orders.order.LoggingOrderObserver;
import ua.edu.ucu.apps.orders.order.Order;
import ua.edu.ucu.apps.orders.order.OrderObserver;
import ua.edu.ucu.apps.orders.order.OrderStatus;
import ua.edu.ucu.apps.orders.payment.CreditCardPaymentStrategy;
import ua.edu.ucu.apps.orders.payment.PayPalPaymentStrategy;

/** Extra tests of my own (the given tests are unchanged). */
class ExtraTest {

    @Test
    void loggingObserverWritesOneLinePerStatus() {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        Order order = new Order();
        order.addItem(new Item("Rose", 25));
        order.setPaymentStrategy(new PayPalPaymentStrategy("a@b.ua"));
        order.setDeliveryStrategy(new PostDeliveryStrategy());
        order.subscribe(new LoggingOrderObserver(new PrintStream(out, true, StandardCharsets.UTF_8)));
        order.processOrder();
        String log = out.toString(StandardCharsets.UTF_8);
        assertEquals(2, log.lines().count());
        assertTrue(log.contains("PAID") && log.contains("SHIPPED"), log);
    }

    @Test
    void declinedPaymentDoesNotDeliver() {
        Order order = new Order();
        order.addItem(new Item("Rose", 25));
        order.setPaymentStrategy(new CreditCardPaymentStrategy("4111 1111 1111 1112"));
        order.setDeliveryStrategy(items -> {
            throw new AssertionError("must not deliver");
        });
        assertFalse(order.processOrder());
        assertEquals(OrderStatus.PAYMENT_FAILED, order.getStatus());
    }

    @Test
    void cardRejectsLettersAndNegativeAmounts() {
        assertFalse(new CreditCardPaymentStrategy("4111 1111 1111 111a").pay(10));
        assertFalse(new CreditCardPaymentStrategy("4111 1111 1111 1111").pay(-5));
        assertFalse(new PayPalPaymentStrategy("a@b").pay(10));
    }

    @Test
    void greetingDependsOnAgeAndSex() {
        assertEquals("Dear Mr. Taras,", MailTemplate.greeting(new Client("Taras", 18, Sex.MALE, "t@x.ua")));
        assertEquals("Hi Olena!", MailTemplate.greeting(new Client("Olena", 17, Sex.FEMALE, "o@x.ua")));
    }

    @Test
    void subscribingTwiceNotifiesOnce() {
        int[] calls = {0};
        Order order = new Order();
        order.addItem(new Item("Rose", 25));
        order.setPaymentStrategy(new PayPalPaymentStrategy("a@b.ua"));
        order.setDeliveryStrategy(new PostDeliveryStrategy());
        OrderObserver observer = (o, s) -> calls[0]++;
        order.subscribe(observer);
        order.subscribe(observer);
        order.processOrder();
        assertEquals(2, calls[0]);
    }
}
