package ua.edu.ucu.apps.orders.mail;

/** A birthday letter; the greeting depends on the client's age and sex. */
public class BirthdayMail implements MailTemplate {
    @Override
    public Mail create(Client client) {
        String body = MailTemplate.greeting(client) + "\n\n"
                + "Happy birthday from all of us at the flower shop! "
                + "Come by this week for a bouquet with a 20% discount.\n\nThe Flower Store";
        return new Mail(client.getEmail(), "Happy birthday, " + client.getName() + "!", body);
    }
}
