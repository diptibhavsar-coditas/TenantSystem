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

//    @Value("${spring.mail.username}")
//    private  String sender;

      @Value("${app.frontend.url}")
      private String frontendUrl;

      public void sendInvitationEmail(String email, String token){
          String invitationLink =frontendUrl+"/provider/register?token=" +token;

          SimpleMailMessage msg = new SimpleMailMessage();

          msg.setTo(email);
          msg.setSubject("Elctricity Provider Email Invitation");

          msg.setText("Dear Eletricity Provider ," +
                  "PLease register your plaform using following link "+invitationLink
                  +" This link will be deactivate after 48 hours "
                  +"Regards , Admin Team "
          );

          mailSender.send(msg);


      }

}
