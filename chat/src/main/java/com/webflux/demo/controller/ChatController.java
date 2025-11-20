package com.webflux.demo.controller;

import com.webflux.demo.entity.ChatMessage;
import com.webflux.demo.service.ChatService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import static org.springframework.http.MediaType.TEXT_EVENT_STREAM_VALUE;

@RestController
@RequestMapping(path = "/api/v1/chat")
@CrossOrigin(origins = "*")
public class ChatController {
    private final ChatService service;

    public ChatController(ChatService service) {
        this.service = service;
    }

    @PostMapping(path = "/send")
    public Mono<Void> send(@RequestBody ChatMessage body) {
        return service.send(body);
    }

    @GetMapping(path = "/messages", produces = TEXT_EVENT_STREAM_VALUE)
    public Flux<ChatMessage> getMessages() {
        return service.chatQueue();
    }
}
