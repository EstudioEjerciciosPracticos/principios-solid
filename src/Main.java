import liskov.EmailNotification;
import liskov.Notification;
import liskov.SmsNotification;
import liskov.WhatsappNotification;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    List<Notification> notifications = new ArrayList<>();

    SmsNotification sms = new SmsNotification("3507108386");
    EmailNotification email = new EmailNotification("wfnaranjo@gmail.com");
    WhatsappNotification whatsapp = new WhatsappNotification("+57 3507108386");

    notifications.add(sms);
    notifications.add(email);
    notifications.add(whatsapp);

    notifications.stream()
            .forEach( notification -> System.out.println(notification.send()));

}
