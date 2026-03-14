package com.experiment.di.config;

import com.experiment.di.model.Student;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public Student studentAnnotationConstructor() {
        System.out.println("\n[AppConfig] Creating studentAnnotationConstructor — Constructor Injection");
        return new Student("STU-ANN-01", "David Lee", "Software Engineering", 3);
    }

    @Bean
    public Student studentAnnotationSetter() {
        System.out.println("\n[AppConfig] Creating studentAnnotationSetter — Setter Injection");
        Student s = new Student();
        s.setStudentId("STU-ANN-02");
        s.setName("Eve Williams");
        s.setCourse("Artificial Intelligence");
        s.setYear(4);
        return s;
    }

    @Bean
    public Student studentAnnotationMixed() {
        System.out.println("\n[AppConfig] Creating studentAnnotationMixed — Mixed Injection");
        Student s = new Student("STU-ANN-03", "Frank Patel", "Cybersecurity", 2);
        s.setCourse("Cybersecurity (Advanced)");
        return s;
    }
}
