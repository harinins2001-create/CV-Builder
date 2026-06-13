package com.cv.cv_generator;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;

import java.util.Properties;

@SpringBootApplication
public class CvGeneratorApplication {

    public static void main(String[] args) {
        SpringApplication.run(CvGeneratorApplication.class, args);
    }

    // 🌐 1. MONGODB ATLAS CONNECTION
    @Bean
    public MongoClient mongoClient() {
        String connectionString = "mongodb+srv://cv_gen:cvgen@cvgenerator.es2udqs.mongodb.net/devcv_db?appName=CvGenerator";
        return MongoClients.create(connectionString);
    }

    @Bean
    public MongoTemplate mongoTemplate() {
        return new MongoTemplate(mongoClient(), "devcv_db");
    }

    // 📧 2. EMAIL SENDER CONFIGURATION (GMAIL SMTP WITH APP PASSWORD)
    @Bean
    public JavaMailSender javaMailSender() {
        JavaMailSenderImpl mailSender = new JavaMailSenderImpl();

        // Gmail SMTP සර්වර් එක සෙට් කරනවා
        mailSender.setHost("smtp.gmail.com");
        mailSender.setPort(587);

        // ⚠️ මෙතන "oyage-email@gmail.com" වෙනුවට ඔයාගේ ඇත්තම Gmail එක දාන්න
        mailSender.setUsername("harinins2001@gmail.com");

        // 🔑 මෙතනට ඔයා Google Account එකෙන් ගත්ත අකුරු 16 පුංචි App Password එක (spaces නැතුව) දාන්න
        mailSender.setPassword("tqlf rdly xcfv xoqy");

        // Gmail වලට අත්‍යවශ්‍ය සෙකියුරිටි සෙටින්ග්ස් (TLS) ටික Java Properties වලින් දෙනවා
        Properties props = mailSender.getJavaMailProperties();
        props.put("mail.transport.protocol", "smtp");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.debug", "true"); // Error එකක් ආවොත් Terminal එකේ බලාගන්න ලේසි වෙන්න True කරනවා

        return mailSender;
    }
}