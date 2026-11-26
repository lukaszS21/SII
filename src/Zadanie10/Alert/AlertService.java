package Zadanie10.Alert;

import Zadanie10.EmailSender;

class AlertService {
    private final SenderNotification sender;

    AlertService(SenderNotification sender) {
        this.sender = sender;
    }

    void alert(String text) {
        sender.send(text);
    }
}