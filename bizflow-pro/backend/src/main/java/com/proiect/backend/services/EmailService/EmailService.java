package com.proiect.backend.services.EmailService;

public interface EmailService {

    /**
     * Send a simple plain-text email.
     * @param from sender email address
     * @param to recipient email address
     * @param subject email subject
     * @param plainText plain text body
     * @return true when SendGrid returns a 2xx status code, false otherwise
     */
    boolean sendSimpleMail(String from, String to, String subject, String plainText);

    /**
     * Send an HTML email.
     * @param from sender email address
     * @param to recipient email address
     * @param subject email subject
     * @param htmlBody html body
     * @return true when SendGrid returns a 2xx status code, false otherwise
     */
    boolean sendHtmlMail(String from, String to, String subject, String htmlBody);
}
