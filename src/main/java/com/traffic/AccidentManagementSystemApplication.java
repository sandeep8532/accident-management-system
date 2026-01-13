
package com.traffic;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling // Enable Spring's scheduled task execution
public class AccidentManagementSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(AccidentManagementSystemApplication.class, args);
    }
 
}
