package com.webflux.demo.service;

import com.webflux.demo.controller.dto.CarDto;
import com.webflux.demo.model.Car;
import com.webflux.demo.repository.CarRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Sinks;

import java.util.Arrays;
import java.util.List;

@Service
public class CarService {
    private final CarRepository repository;
    private final Sinks.Many<Car> carEventsSink;

    public CarService(CarRepository repository) {
        this.repository = repository;
        this.carEventsSink = Sinks.many().multicast().onBackpressureBuffer();
    }

    public Mono<Car> createCar(Car car) {
        return this.repository.save(car)
                .doOnNext(carEventsSink::tryEmitNext)
                .onErrorResume(e -> {
                    System.err.println("Error saving car: " + e.getMessage());
                    // In case of error, just return a failed Mono
                    return Mono.error(new RuntimeException("Could not save car."));
                });
    }

    public Flux<Car> getAllCars() {
        Flux<Car> currentCars = repository.findAll();
        return Flux.concat(currentCars, carEventsSink.asFlux());
    }

    public void closeCarStream() {
        carEventsSink.tryEmitComplete();
    }

    private List<CarDto> getCars() {
        return Arrays.asList(
                new CarDto(1, "Ford", "Mondeo"),
                new CarDto(2, "Peugeot", "208"),
                new CarDto(3, "Volkswagen", "Bora"),
                new CarDto(4, "Toyota", "Corolla"),
                new CarDto(5, "Fiat", "Siena"),
                new CarDto(6, "BMW", "X1"),
                new CarDto(7, "Audi", "C12"),
                new CarDto(8, "Susuki", "Fun"),
                new CarDto(9, "Mercedes Benz", "a22"),
                new CarDto(10, "Renault", "Kwid")
        );
    }
}
