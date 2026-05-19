package com.owse.simulador_scanner.application.dto;

import java.io.Serializable;
import java.time.LocalDateTime;

public record ScannerPayloadDTO(
    String truckPlate,
    String containerNumber,
    String scannerLocation,
    LocalDateTime scanTimestamp
) implements Serializable {}
