package com.ganecamp.dbservice;

import org.springframework.boot.SpringApplication;

public class TestGanecampDbServiceApplication {

    public static void main(String[] args) {
        SpringApplication.from(GanecampDbServiceApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
