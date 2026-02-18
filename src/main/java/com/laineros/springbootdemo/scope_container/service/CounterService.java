package com.laineros.springbootdemo.scope_container.service;

import org.springframework.stereotype.Service;

@Service
public class CounterService {
    private int counter = 0;
    public int increment() {
        return ++counter;
    }
}
