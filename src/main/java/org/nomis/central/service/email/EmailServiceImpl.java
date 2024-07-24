package org.nomis.central.service.email;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.exception.MailNotSentException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;





import static java.nio.charset.StandardCharsets.UTF_8;
import static org.springframework.mail.javamail.MimeMessageHelper.MULTIPART_MODE_MIXED;

@Service
@Slf4j
@RequiredArgsConstructor
public class EmailServiceImpl {

    private final JavaMailSender mailSender;

    @Async
    public void sendEmail(
            String to,
            String userName,
            EMAILTemplateName emailTemplateName,
            String password,
            String subject

    ) throws MessagingException {


        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, MULTIPART_MODE_MIXED, UTF_8.name());

            String emailBody = String.format("Hello, %s\n" +
                    "You are signing up on NOMIS Central Repository. Here is your username and password to access your account. \n" +
                    "username = " + userName + "\n" + "password = " + password + "\n" +
                    "Best regards, \n" +
                    "Nomis Team", userName, password);

            helper.setFrom("testnomiscentral@gmail.com");
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(emailBody);

            mailSender.send(mimeMessage);
            log.info("Email sent successfully to {}", to);
        } catch (MessagingException ex) {
            log.error("Failed to send email to {}: {}", to, ex.getMessage());
            throw new MailNotSentException("Mail not sent to " + to);
        }
    }



    @Async
    public void sendMfaTokenEmail(
            String to,
            String userName,
            EMAILTemplateName emailTemplateName,
            String  mfaToken,
            String subject


    ) throws MessagingException {


        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, MULTIPART_MODE_MIXED, UTF_8.name());

            String emailBody = String.format("Hello, %s\n" +
                    "You have enabled Multi-factor Authentication.use the token below to Verify your MFA. \n" +
                    "token: " +  mfaToken + "\n" +
                    "Best regards, \n" +
                    "Nomis Team", userName,  mfaToken);

            helper.setFrom("testnomiscentral@gmail.com");
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(emailBody);

            mailSender.send(mimeMessage);
            log.info("MFA  Token sent successfully to {}", to);
        } catch (MessagingException ex) {
            log.error("Failed to send token to {}: {}", to, ex.getMessage());
            throw new MailNotSentException("Mail not sent to " + to);
        }
    }



}