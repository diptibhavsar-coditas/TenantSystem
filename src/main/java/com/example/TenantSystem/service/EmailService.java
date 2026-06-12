package com.example.TenantSystem.service;


import com.example.TenantSystem.Entity.master.EmailDetails;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class EmailService {
    private final JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private  String sender;

    public String sendSimpleMail(EmailDetails emailDetails)
    {
        try {
            SimpleMailMessage mailMessage = new SimpleMailMessage();

            mailMessage.setFrom(sender);

            mailMessage.setTo(emailDetails.getRecipient());
            mailMessage.setText(emailDetails.getMessage());
            mailMessage.setSubject(emailDetails.getSubject());

            mailSender.send(mailMessage);

            return "Mail has been sent successfully";

        }
        catch(Exception e){
            log.error("Error at sending mail : {}" ,e.getMessage());
            return "Error While Sending the mail";
        }


    }
}
