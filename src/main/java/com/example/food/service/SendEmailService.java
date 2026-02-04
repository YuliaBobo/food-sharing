package com.example.food.service;

import org.apache.logging.log4j.message.SimpleMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class SendEmailService {
    @Autowired
    private JavaMailSenderImpl mailSender;
    /**
     * 发送纯文本邮件
     *
     * @param to      收件人地址
     * @param subject 邮件标题
     * @param text    邮件内容
     */
    public void sendSimpleEmail(String from, String to, String subject, String text) {
        SimpleMailMessage mailMessage = new SimpleMailMessage();
        mailMessage.setFrom(from);
        mailMessage.setSubject(subject);
        mailMessage.setTo(to);
        mailMessage.setText(text);
        try {
            mailSender.send(mailMessage);
            System.out.println("邮件发送成功！");
        } catch (MailException e) {
            System.out.println("邮件发送失败");
            e.printStackTrace();
        }
    }
}
