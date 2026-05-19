package com.owse.simulador_scanner.application.service;

import com.owse.simulador_scanner.application.dto.ScannerPayloadDTO;
import com.owse.simulador_scanner.infrastructure.config.JmsConfig;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class ScannerService {

    private final JmsTemplate jmsTemplate;

    public void sendToTriage(ScannerPayloadDTO payload) {
        log.info("Enfileirando payload do scanner para placa: {}", payload.truckPlate());
        jmsTemplate.convertAndSend(JmsConfig.SCANNER_PAYLOAD_QUEUE, payload);
    }
}
