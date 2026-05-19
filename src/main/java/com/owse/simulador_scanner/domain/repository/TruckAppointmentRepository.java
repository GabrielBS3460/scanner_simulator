package com.owse.simulador_scanner.domain.repository;

import com.owse.simulador_scanner.domain.entity.TruckAppointment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface TruckAppointmentRepository extends JpaRepository<TruckAppointment, Long> {
    Optional<TruckAppointment> findByTruckPlate(String truckPlate);
}
