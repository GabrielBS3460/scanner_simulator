package com.owse.simulador_scanner.application.dto;

import java.io.Serializable;

public record TriageDecisionDTO(
    String truckPlate,
    String containerNumber,
    String decision,
    String reason
) implements Serializable {}
