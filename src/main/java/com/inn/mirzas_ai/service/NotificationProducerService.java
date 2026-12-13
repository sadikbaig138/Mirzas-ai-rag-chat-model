package com.inn.mirzas_ai.service;

import com.inn.mirzas_ai.dto.OtpNotificationDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class NotificationProducerService {

    private KafkaTemplate<String, OtpNotificationDTO> kafkaTemplate;

    private final String TOPIC="otp-notification";

    public NotificationProducerService(KafkaTemplate<String,OtpNotificationDTO> kafkaTemplate){
        this.kafkaTemplate=kafkaTemplate;
    }

    public void sendOtpToUser(OtpNotificationDTO dto){
        this.kafkaTemplate.send(TOPIC,dto.eventId(),dto).whenComplete((result,exception)->{
            if(exception!=null){
                log.error("Ecception while sending notification {}",exception);
            }else {
                log.info("Notification send successfully {}",result.getRecordMetadata().offset());
            }
        });
    }
}
