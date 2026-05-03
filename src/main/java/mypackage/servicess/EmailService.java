//package mypackage.servicess;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.mail.SimpleMailMessage;
//import org.springframework.mail.javamail.JavaMailSender;
//import org.springframework.stereotype.Service;
//
//@Service
//public class EmailService {
//	
//	@Autowired
//	JavaMailSender mailSender;
//	public void sendMail(String toEmail , String password) {
//		SimpleMailMessage message = new SimpleMailMessage();
//		message.setTo(toEmail);
//		message.setSubject("Registration Successful...❤️👍");
//		message.setText(
//				"Welcome to Online Voting System 🎉\n\n" + 
//				"Your account has been created Successfully.\n\n"+
//				"Your password : " + password + "\n\n" +
//				"please keep it safe."
//				);
//					mailSender.send(message);
//	}
//	
//}
//

package mypackage.servicess;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendMail(String toEmail, String password) {

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setSubject("Registration Successful");

        message.setText(
            "Hello User,\n\n" +
            "You have successfully registered.\n\n" +
            "Your Password is: " + password + "\n\n" +
            "Thank you!"
        );

        mailSender.send(message);
    }
}
