package com.webflux.demo.controller;

import com.webflux.demo.entity.ArrivalAppointment;
import com.webflux.demo.service.ArrivalAppointmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import static org.springframework.http.MediaType.TEXT_EVENT_STREAM_VALUE;

@RestController
@RequestMapping(path = "/api/v1/arrivals")
public class ArrivalAppointmentController {
    private final ArrivalAppointmentService service;

    public ArrivalAppointmentController(ArrivalAppointmentService service) {
        this.service = service;
    }

    @GetMapping(produces = TEXT_EVENT_STREAM_VALUE)
    public Flux<ArrivalAppointment> findAll() {
        return service.findAll();
    }

    @PostMapping(path = "/add")
    public ResponseEntity<Mono<ArrivalAppointment>> create(@RequestBody ArrivalAppointment body) {
        return new ResponseEntity<Mono<ArrivalAppointment>>(service.save(body), HttpStatus.CREATED);
    }
}
