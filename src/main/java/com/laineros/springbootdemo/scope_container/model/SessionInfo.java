package com.laineros.springbootdemo.scope_container.model;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class SessionInfo {
    @Value("${session.name}")
    private String name;
    
    public void print() {
        System.out.println(name);
    }
}
