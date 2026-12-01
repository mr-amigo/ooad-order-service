package ua.edu.ucu.apps.orders.mail;

/** A gift letter: chocolates for clients under 18, wine otherwise. */
public class GiftMail implements MailTemplate {
    @Override
    public Mail create(Client client) {
        String gift = client.getAge() < ADULT_AGE ? "a box of chocolates" : "a bottle of wine";
        String body = MailTemplate.greeting(client) + "\n\n"
                + "Thank you for shopping with us. Your next order comes with " + gift + " as our gift.\n\n"
                + "The Flower Store";
        return new Mail(client.getEmail(), "A gift for you", body);
    }
}
