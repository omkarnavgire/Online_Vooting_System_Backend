
//package mypackage.servicess;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.mail.javamail.JavaMailSender;
//import org.springframework.stereotype.Service;
//
//import jakarta.mail.internet.InternetAddress;
//import jakarta.mail.internet.MimeMessage;
//import mypackage.model.Email;
//
//@Service
//public class EmailService {
//
//    @Autowired
//    private JavaMailSender mailSender;
//
//    @Value("${spring.mail.username}")
//    private String user_name;
//
//    public void sendmail(Email e) {
//    	
//    	
//
//        try {
//
//            MimeMessage message =
//                    mailSender.createMimeMessage();
//
//            message.setFrom(
//                    new InternetAddress(user_name)
//            );
//
//            message.setRecipients(
//                    MimeMessage.RecipientType.TO,
//                    InternetAddress.parse(
//                            e.getEmail_address()
//                    )
//            );
//
//            message.setSubject(
//                    e.getSubject()
//            );
//
//            message.setContent(
//                    e.getMessage(),
//                    "text/html; charset=UTF-8"
//            );
//
//            mailSender.send(message);
//
//            System.out.println(
//                    "Mail Sent Successfully"
//            );
//
//        } catch (Exception ex) {
//
//            ex.printStackTrace();
//        }
//    }
//}

package mypackage.servicess;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import mypackage.model.Email;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String user_name;

    public void sendmail(Email e) {

        try {

            MimeMessage message =
                    mailSender.createMimeMessage();

            message.setFrom(
                    new InternetAddress(user_name)
            );

            message.setRecipients(
                    MimeMessage.RecipientType.TO,
                    InternetAddress.parse(
                            e.getEmail_address()
                    )
            );

            message.setSubject(
                    e.getSubject()
            );

            message.setContent(
                    e.getMessage(),
                    "text/html; charset=UTF-8"
            );

            mailSender.send(message);

            System.out.println(
                    "Mail Sent Successfully"
            );

        } catch (Exception ex) {

            ex.printStackTrace();
        }
    }

    // AUTO PASSWORD GENERATOR
    public String generatePassword(int length) {

        String chars =
                "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

        StringBuilder password =
                new StringBuilder();

        java.util.Random random =
                new java.util.Random();

        for (int i = 0; i < length; i++) {

            password.append(
                    chars.charAt(
                            random.nextInt(chars.length())
                    )
            );
        }

        return password.toString();
    }
}