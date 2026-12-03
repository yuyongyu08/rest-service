package com.example.rest_service;

import java.util.concurrent.atomic.AtomicLong;

import org.springframework.web.bind.annotation.*;

@RestController
public class GreetingController {

    private static final String template = "Hello, %s!";
    private final AtomicLong counter = new AtomicLong();

    @org.springframework.beans.factory.annotation.Value("${app.env:unknown}")
    private String appEnv;

    @GetMapping("/env")
    public String env() {
        return appEnv;
    }


    @GetMapping("/greeting1")
    public Greeting greeting1(@RequestParam(defaultValue = "World") String name) {
        return new Greeting(counter.incrementAndGet(), template.formatted(name), "greeting1");
    }

    @RequestMapping(value = "/greeting2", method = RequestMethod.GET)
    public Greeting greeting2(@RequestParam(defaultValue = "World") String name) {
        return new Greeting(counter.incrementAndGet(), template.formatted(name), "greeting2");
    }

    @RequestMapping(path = "/greeting3", method = RequestMethod.GET)
    public Greeting greeting3(@RequestParam(defaultValue = "World") String name) {
        return new Greeting(counter.incrementAndGet(), template.formatted(name), "greeting3");
    }

    @RequestMapping(path = "/greeting4", method = RequestMethod.GET)
    public Greeting greeting4(@RequestParam(defaultValue = "World") String name) {
        return new Greeting(counter.incrementAndGet(), template.formatted(name), "greeting4");
    }
}