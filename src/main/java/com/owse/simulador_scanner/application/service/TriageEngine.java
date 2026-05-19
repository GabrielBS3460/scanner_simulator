package com.owse.simulador_scanner.application.service;

import com.owse.simulador_scanner.application.dto.ScannerPayloadDTO;
import com.owse.simulador_scanner.application.dto.TriageDecisionDTO;
import com.owse.simulador_scanner.domain.entity.ContainerBlock;
import com.owse.simulador_scanner.domain.entity.TruckAppointment;
import com.owse.simulador_scanner.domain.repository.ContainerBlockRepository;
import com.owse.simulador_scanner.domain.repository.TruckAppointmentRepository;
import com.owse.simulador_scanner.infrastructure.config.JmsConfig;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class TriageEngine {

    private final TruckAppointmentRepository appointmentRepository;
    private final ContainerBlockRepository blockRepository;
    private final JmsTemplate jmsTemplate;

    @Transactional
    @JmsListener(destination = JmsConfig.SCANNER_PAYLOAD_QUEUE)
    public void processTriage(ScannerPayloadDTO payload) {
        log.info("Iniciando triagem para placa: {}", payload.truckPlate());

        String decision = "LIBERADO";
        String reason = "Triagem concluída com sucesso";

        Optional<TruckAppointment> appointment = appointmentRepository.findByTruckPlate(payload.truckPlate());
        if (appointment.isEmpty()) {
            decision = "BLOQUEADO";
            reason = "Caminhão sem agendamento válido";
        } else {
            List<ContainerBlock> blocks = blockRepository.findByContainerNumberAndActiveTrue(payload.containerNumber());
            if (!blocks.isEmpty()) {
                decision = "BLOQUEADO";
                reason = "Contêiner possui bloqueios ativos: " + blocks.getFirst().getBlockType();
            }
        }

        TriageDecisionDTO triageDecision = new TriageDecisionDTO(
            payload.truckPlate(),
            payload.containerNumber(),
            decision,
            reason
        );

        log.info("Decisão de triagem: {} - Motivo: {}", decision, reason);
        
        jmsTemplate.convertAndSend(JmsConfig.TRIAGE_DECISION_TOPIC, triageDecision);
        log.info("Decisão publicada no tópico: {}", JmsConfig.TRIAGE_DECISION_TOPIC);
    }
}
