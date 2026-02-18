package com.laineros.springbootdemo.scope_container;

import com.laineros.springbootdemo.scope_container.model.SessionInfo;
import com.laineros.springbootdemo.scope_container.service.CounterService;
import com.laineros.springbootdemo.scope_container.service.SessionService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

import java.util.Arrays;

@SpringBootApplication
public class ScopeContainerApplication implements CommandLineRunner {

    private final CounterService counterService;
    private final SessionService sessionService;
    private final SessionInfo sessionInfo;

    public ScopeContainerApplication(CounterService counterService,
                                     SessionService sessionService, SessionInfo sessionInfo) {
        this.counterService = counterService;
        this.sessionService = sessionService;
        this.sessionInfo = sessionInfo;
    }

    public static void main(String[] args) {
        SpringApplication.run(ScopeContainerApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println(counterService.increment());
        System.out.println(counterService.increment());
        System.out.println(counterService.increment());

        sessionService.printSession();
        sessionService.printSession();
        sessionService.printSession();

        sessionInfo.print();
    }

    @Bean
    CommandLineRunner runner(ApplicationContext context) {
        return args -> {
            SessionService sessionService = context.getBean(SessionService.class);
            System.out.println(sessionService);
        };
    }
    
    @Bean
    CommandLineRunner printBeans(ApplicationContext context) {
        return args -> {
            String[] beanNames = context.getBeanDefinitionNames();
            Arrays.sort(beanNames);
            for (String name : beanNames) {
                System.out.println(name);
            }
        };
    }
}
