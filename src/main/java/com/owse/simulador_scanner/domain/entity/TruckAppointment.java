package com.owse.simulador_scanner.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "truck_appointments")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class TruckAppointment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String truckPlate;

    @Column(nullable = false)
    private String bookingNumber;

    @Column(nullable = false)
    private LocalDateTime appointmentTime;

    @Column(nullable = false)
    private String status;
}
