package Zadanie10;

import Zadanie10.Alert.SenderNotification;

public class EmailSender implements SenderNotification {

    @Override
    public void send(String s) {
        System.out.println(("ALERT: " + s));
    }
}