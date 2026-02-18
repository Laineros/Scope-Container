package com.laineros.springbootdemo.scope_container.service;

import com.laineros.springbootdemo.scope_container.model.SessionData;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Service;

@Service
public class SessionService {
    //private final SessionData sessionData;

    private final ObjectProvider<SessionData> sessionDataProvider;

    public SessionService(ObjectProvider<SessionData> sessionDataProvider) {
        this.sessionDataProvider = sessionDataProvider;
    }

    public void printSession() {
        SessionData sessionData = sessionDataProvider.getObject();
        System.out.println(sessionData.getUuid());
    }
}
