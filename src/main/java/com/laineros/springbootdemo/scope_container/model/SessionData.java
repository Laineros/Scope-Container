package com.laineros.springbootdemo.scope_container.model;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@Scope("prototype")
public class SessionData {
    private final String uuid = UUID.randomUUID().toString();

    public String getUuid() {
        return uuid;
    }
}
