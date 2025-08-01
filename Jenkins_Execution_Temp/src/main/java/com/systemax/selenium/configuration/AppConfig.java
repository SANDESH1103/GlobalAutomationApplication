package com.systemax.selenium.configuration;


import org.openqa.selenium.WebDriver;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@Configuration
public class AppConfig {
@Bean
public ConcurrentMap<String, WebDriver> driverMap() {
	return new ConcurrentHashMap<>();
}
}

