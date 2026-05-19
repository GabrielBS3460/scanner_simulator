package com.owse.simulador_scanner.api.controller;

import com.owse.simulador_scanner.application.dto.ScannerPayloadDTO;
import com.owse.simulador_scanner.application.service.ScannerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/scanner")
@RequiredArgsConstructor
public class ScannerController {

    private final ScannerService scannerService;

    @PostMapping("/payload")
    public ResponseEntity<Void> receivePayload(@RequestBody ScannerPayloadDTO payload) {
        // Validação básica implícita pelo Jackson/Record
        scannerService.sendToTriage(payload);
        return ResponseEntity.accepted().build();
    }
}
