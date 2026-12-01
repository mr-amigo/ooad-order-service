package ua.edu.ucu.apps.orders.delivery;

import java.util.List;
import java.util.UUID;
import ua.edu.ucu.apps.orders.order.Item;

/** Delivers with DHL; the tracking note starts with "DHL". */
public class DhlDeliveryStrategy implements Delivery {
    @Override
    public String deliver(List<Item> items) {
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("nothing to deliver");
        }
        String number = "JD" + UUID.randomUUID().toString().replace("-", "").substring(0, 10).toUpperCase();
        return "DHL: " + items.size() + " item(s), tracking number " + number;
    }
}
