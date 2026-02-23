package liskov;

public class EmailNotification extends Notification{
    private String emailContact;

    public EmailNotification(String emailContact) {
        super();
        this.emailContact = emailContact;
    }

    @Override
    public String send() {
        return "Mensaje enviado a: " + emailContact;
    }
}
