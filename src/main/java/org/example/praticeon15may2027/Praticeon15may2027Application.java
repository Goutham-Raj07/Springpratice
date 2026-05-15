package org.example.praticeon15may2027;

import org.example.praticeon15may2027.Reposit.Emprepo;
import org.example.praticeon15may2027.Service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Praticeon15may2027Application implements CommandLineRunner {

    @Autowired
    EmpService service;

    public static void main(String[] args) {
        SpringApplication.run(Praticeon15may2027Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

//        service.addemp("arun",200000,"lead","aids","it");
//        service.addemp("Chelaom",15000,"manager","aids","it");
        System.out.println(service.listall());


    }
}
