package org.nomis.central.emailSerivice;

public class MailSenderException extends RuntimeException{
    public MailSenderException(String message) {
        super(message);
    }
}
