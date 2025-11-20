package com.webflux.demo.service;

import com.webflux.demo.entity.ChatMessage;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Sinks;

@Service
public class ChatService {
    private final Sinks.Many<ChatMessage> eventSink;
    private final Flux<ChatMessage> flux;

    public ChatService() {
        this.eventSink = Sinks.many().multicast().onBackpressureBuffer();
        this.flux = eventSink.asFlux().publish().autoConnect();
    }

    public Mono<Void> send(ChatMessage chatMessage) {
        eventSink.tryEmitNext(chatMessage);
        return Mono.empty();
    }

    public Flux<ChatMessage> chatQueue() {
        return flux;
    }
}
