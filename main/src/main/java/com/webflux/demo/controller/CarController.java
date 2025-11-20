package com.webflux.demo.controller;

import com.webflux.demo.controller.dto.CarDto;
import com.webflux.demo.model.Car;
import com.webflux.demo.service.CarService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import static org.springframework.http.MediaType.TEXT_EVENT_STREAM_VALUE;

@RestController
@RequestMapping(path = "/api/v1/car")
public class  CarController {

    private final CarService service;

    public CarController(CarService service) {
        this.service = service;
    }

    @GetMapping(path = "/{carId}")
    public Mono<CarDto> getCarById(@PathVariable("carId") Integer id) {
        return Mono.just(new CarDto(id, "BRAND", "MODEL"));
    }

    @GetMapping(produces = TEXT_EVENT_STREAM_VALUE)
    public ResponseEntity<Flux<Car>> getAllCars() {
        Flux<Car> cars = this.service.getAllCars();
        return new ResponseEntity<>(cars, HttpStatus.OK);
    }

    @PostMapping(path = "/add")
    public ResponseEntity<Mono<Car>> createCar(@RequestBody Car body) {
        return new ResponseEntity<>(this.service.createCar(body), HttpStatus.OK);
    }

    @GetMapping(path = "/close")
    public void closeStream() {
        service.closeCarStream();
    }
}
