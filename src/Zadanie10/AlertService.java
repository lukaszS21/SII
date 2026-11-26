package Zadanie10;

class AlertService {
    private final EmailSender sender = new EmailSender();

    void alert(String text) {
        sender.send( text);
    }
}