package com.example.assignment_1_sof3012.Mails;

import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeBodyPart;
import jakarta.mail.internet.MimeMessage;
import jakarta.mail.internet.MimeMultipart;

import java.util.Properties;

public class SendMailTest {
    private static final String username = "hieulm24@gmail.com";
    private static final String password = "shtb oqoc pesz sdhv";

    public static void sendMail(String to, String subject, String htmlBody) throws Exception {
        Properties mailProps = new Properties();
        mailProps.put("mail.smtp.host", "smtp.gmail.com");
        mailProps.put("mail.smtp.port", "587");
        mailProps.put("mail.smtp.auth", "true");
        mailProps.put("mail.smtp.starttls.enable", "true");
        mailProps.put("mail.smtp.from", username);

        Session mailSession = Session.getInstance(mailProps, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(username, password);
            }
        });

        MimeMessage message = new MimeMessage(mailSession);
        message.setFrom(new InternetAddress(username));
        message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
        message.setSubject(subject, "UTF-8");

        MimeBodyPart mbp = new MimeBodyPart();
        mbp.setContent(htmlBody, "text/html;charset=UTF-8");

        Multipart mp = new MimeMultipart();
        mp.addBodyPart(mbp);

        message.setContent(mp);

        Transport.send(message);
    }

    // Nếu muốn vẫn giữ main test
    public static void main(String[] args) throws Exception {
        String subject = "Test email xuống dòng " + System.currentTimeMillis();
        String body = "Content \nhere: \n" + System.currentTimeMillis();
        sendMail("hieu2k4boy@gmail.com", subject, body.replace("\n", "<br/>"));
    }
}
