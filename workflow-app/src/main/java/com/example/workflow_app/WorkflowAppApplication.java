package com.example.workflow_app;

import org.camunda.bpm.engine.RuntimeService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class WorkflowAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(WorkflowAppApplication.class, args);
	}

	@Bean
	public CommandLineRunner startProcess(RuntimeService runtimeService) {
		return args -> {
			runtimeService.startProcessInstanceByKey("approval-processs");
			System.out.println(">>> Proceso arrancado automáticamente");
		};
	}
}