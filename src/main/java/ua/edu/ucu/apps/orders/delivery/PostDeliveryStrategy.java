package ua.edu.ucu.apps.orders.delivery;

import java.util.List;
import java.util.UUID;
import ua.edu.ucu.apps.orders.order.Item;

/** Delivers with Ukrposhta; the tracking note starts with "Ukrposhta". */
public class PostDeliveryStrategy implements Delivery {
    @Override
    public String deliver(List<Item> items) {
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("nothing to deliver");
        }
        String number = "UA" + UUID.randomUUID().toString().replace("-", "").substring(0, 10).toUpperCase();
        return "Ukrposhta: " + items.size() + " item(s), tracking number " + number;
    }
}
