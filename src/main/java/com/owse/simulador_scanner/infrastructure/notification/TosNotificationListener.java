package com.owse.simulador_scanner.infrastructure.notification;

import com.owse.simulador_scanner.application.dto.TriageDecisionDTO;
import com.owse.simulador_scanner.infrastructure.config.JmsConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class TosNotificationListener {

    @JmsListener(
        destination = JmsConfig.TRIAGE_DECISION_TOPIC,
        containerFactory = "topicListenerContainerFactory"
    )
    public void onDecisionReceived(TriageDecisionDTO decision) {
        log.info("### NOTIFICAÇÃO TOS ### Recebida decisão para placa {}: {} ({})", 
            decision.truckPlate(), 
            decision.decision(), 
            decision.reason());
    }
}
