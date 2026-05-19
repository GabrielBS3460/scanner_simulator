package com.owse.simulador_scanner.infrastructure.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.owse.simulador_scanner.application.dto.ScannerPayloadDTO;
import com.owse.simulador_scanner.application.dto.TriageDecisionDTO;
import jakarta.jms.JMSException;
import jakarta.jms.Message;
import jakarta.jms.Session;
import jakarta.jms.TextMessage;
import org.springframework.jms.support.converter.MessageConversionException;
import org.springframework.jms.support.converter.MessageConverter;
import org.springframework.stereotype.Component;

@Component
public class SmartScannerConverter implements MessageConverter {

    private final ObjectMapper mapper;

    public SmartScannerConverter() {
        this.mapper = new ObjectMapper();
        this.mapper.registerModule(new JavaTimeModule());
        this.mapper.disable(com.fasterxml.jackson.databind.SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }

    @Override
    public Message toMessage(Object object, Session session) throws JMSException, MessageConversionException {
        try {
            String json = mapper.writeValueAsString(object);
            TextMessage message = session.createTextMessage(json);
            if (object instanceof ScannerPayloadDTO) {
                message.setStringProperty("_type", "scanner-payload");
            } else if (object instanceof TriageDecisionDTO) {
                message.setStringProperty("_type", "triage-decision");
            }
            return message;
        } catch (Exception e) {
            throw new MessageConversionException("Erro ao serializar objeto para JSON", e);
        }
    }

    @Override
    public Object fromMessage(Message message) throws JMSException, MessageConversionException {
        if (!(message instanceof TextMessage textMessage)) {
            throw new MessageConversionException("Apenas TextMessage é suportado");
        }

        try {
            String json = textMessage.getText();
            String typeId = message.getStringProperty("_type");

            if ("triage-decision".equals(typeId)) {
                return mapper.readValue(json, TriageDecisionDTO.class);
            }

            return mapper.readValue(json, ScannerPayloadDTO.class);
        } catch (Exception e) {
            throw new MessageConversionException("Erro ao deserializar JSON", e);
        }
    }
}
