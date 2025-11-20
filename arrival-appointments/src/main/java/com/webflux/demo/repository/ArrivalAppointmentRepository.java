package com.webflux.demo.repository;

import com.webflux.demo.entity.ArrivalAppointment;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ArrivalAppointmentRepository extends R2dbcRepository<ArrivalAppointment, Integer> {
}
