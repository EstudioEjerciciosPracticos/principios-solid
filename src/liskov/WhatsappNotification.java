package liskov;

public class WhatsappNotification extends Notification {
    private String phoneNumber;

    public WhatsappNotification(String phoneNumber) {
        super();
        this.phoneNumber = phoneNumber;
    }

    @Override
    public String send() {
        return "Mensaje enviado a: " + phoneNumber;
    }
}
