package com.klu.student;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public Student student() {

        Student s = new Student(101, "Rahul");
        s.setCourse("Computer Science");
        s.setYear(2);

        return s;
    }
}