package com.rdkp63.ecom_analytics_services;

import org.springframework.boot.SpringApplication;

public class TestEcomAnalyticsServicesApplication {

	public static void main(String[] args) {
		SpringApplication.from(EcomAnalyticsServicesApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
