package com.Human_cat_Ai.YoloV8.Consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

import com.Human_cat_Ai.YoloV8.Dto.Alert;
import com.Human_cat_Ai.YoloV8.Service.MailService;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.time.LocalTime;
import java.util.Base64;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class DetectionConsumer {

    private final MailService mailService;
    private final SimpMessagingTemplate messagingTemplate;
    private final ObjectMapper mapper = new ObjectMapper();

    private final Map<String, LocalTime> lastMailTime = new ConcurrentHashMap<>();

    public DetectionConsumer(SimpMessagingTemplate messagingTemplate,
                             MailService mailService) {
        this.messagingTemplate = messagingTemplate;
        this.mailService = mailService;
    }

    @KafkaListener(topics = "detection-topic")
    public void listen(String message) throws Exception {

        Alert alert = mapper.readValue(message, Alert.class);

        System.out.println("MESAJ: " + alert.getLabel());

        messagingTemplate.convertAndSend("/topic/alerts", alert);
    

        if (!"person".equals(alert.getLabel())) return;

        LocalTime now = LocalTime.now();
        LocalTime last = lastMailTime.get("person");

        if (last != null &&
        	    java.time.Duration.between(last, now).getSeconds() < 10) {

        	    System.out.println("⛔ MAIL SPAM BLOCKED");
        	    return;
        	}
        lastMailTime.put("person", now);

        // 🔥 BASE64 IMAGE
        byte[] imageBytes = Base64.getDecoder().decode(alert.getImageBase64());

        mailService.sendMailWithImage(
                "Person detected at " + now,
                imageBytes
        );
    }
}