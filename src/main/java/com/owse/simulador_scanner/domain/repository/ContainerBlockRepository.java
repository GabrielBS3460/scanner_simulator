package com.owse.simulador_scanner.domain.repository;

import com.owse.simulador_scanner.domain.entity.ContainerBlock;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ContainerBlockRepository extends JpaRepository<ContainerBlock, Long> {
    List<ContainerBlock> findByContainerNumberAndActiveTrue(String containerNumber);
}
