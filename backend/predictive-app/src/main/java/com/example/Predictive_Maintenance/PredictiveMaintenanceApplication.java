package com.example.Predictive_Maintenance;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.example.Predictive_Maintenance")
public class PredictiveMaintenanceApplication {

	public static void main(String[] args) {
		SpringApplication.run(PredictiveMaintenanceApplication.class, args);
	}
}
