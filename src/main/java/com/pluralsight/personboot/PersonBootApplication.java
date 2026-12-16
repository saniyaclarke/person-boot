package com.pluralsight.personboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class PersonBootApplication {

    public static void main(String[] args) {
       ApplicationContext beanbag = SpringApplication.run(PersonBootApplication.class, args);

//       for(String beanName : beanbag.getBeanDefinitionNames()){
//           System.out.println(beanName);
       }
    }


