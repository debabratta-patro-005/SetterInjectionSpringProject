package com.kodnest.setterinjectionspringproject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SetterInjectionSpringProjectApplication {

    public static void main(String[] args) {
       ApplicationContext ac = SpringApplication.run(SetterInjectionSpringProjectApplication.class, args);

       Employee emp = ac.getBean(Employee.class);
        System.out.println(emp);
    }

}
