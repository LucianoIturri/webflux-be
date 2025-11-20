package com.webflux.demo.service;

import com.webflux.demo.entity.ArrivalAppointment;
import com.webflux.demo.repository.ArrivalAppointmentRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Sinks;

@Service
public class ArrivalAppointmentService {
    private final ArrivalAppointmentRepository repository;
    private final Sinks.Many<ArrivalAppointment> eventSink;

    public ArrivalAppointmentService(ArrivalAppointmentRepository repository) {
        this.repository = repository;
        this.eventSink = Sinks.many().replay().latest();
    }

    public Mono<ArrivalAppointment> save(ArrivalAppointment arrivalAppointment) {
        return this.repository.save(arrivalAppointment)
                .doOnNext(eventSink::tryEmitNext)
                .onErrorResume(e -> {
                    System.err.println("Error saving appointment: " + e.getMessage());
                    return Mono.error(new RuntimeException("Could not save appointment."));
                });
    }

    public Flux<ArrivalAppointment> findAll() {
        return repository.findAll()
                .mergeWith(eventSink.asFlux())
                .doOnCancel(() -> System.out.println("SSE client disconnected"))
                .doFinally(signalType -> System.out.println("SSE finished by ".concat(signalType.toString())));
    }
}
