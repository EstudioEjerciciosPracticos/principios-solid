package liskov;

public class SmsNotification extends Notification {

     String phoneNumber;

     public SmsNotification(String phoneNumber) {
        super();
        this.phoneNumber = phoneNumber;
     }

    @Override
    public String send() {
        return "Mensaje enviado a: " + phoneNumber;
    }
}
