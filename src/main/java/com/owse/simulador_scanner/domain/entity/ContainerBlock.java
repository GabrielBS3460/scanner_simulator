package com.owse.simulador_scanner.domain.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "container_blocks")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ContainerBlock {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String containerNumber;

    @Column(nullable = false)
    private String blockType;

    @Column(nullable = false)
    private Boolean active;
}
