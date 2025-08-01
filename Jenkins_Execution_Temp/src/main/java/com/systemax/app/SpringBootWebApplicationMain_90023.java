package com.systemax.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

import com.systemax.selenium.action.GlobalVariables;

@SpringBootApplication
@EnableMongoRepositories(basePackages = "com.systemax.selenium.repository")
@ComponentScan(basePackages = "com.systemax.selenium.*")
//@ComponentScan(basePackages = "com.systemax.selenium")
public class SpringBootWebApplicationMain_90023 extends SpringBootServletInitializer {

	protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
		return application.sources(SpringBootWebApplicationMain_90023.class);
	}

	public static void main(String[] args) throws Exception {
		GlobalVariables.projectFolderPath = System.getProperty("user.dir");

		System.out.println("GlobalVariables.projectFolderPath=> " + GlobalVariables.projectFolderPath);
		SpringApplication.run(SpringBootWebApplicationMain_90023.class, args);
	}

	@Bean
	public InternalResourceViewResolver jspViewResolver() {
		InternalResourceViewResolver resolver = new InternalResourceViewResolver();
		resolver.setPrefix("/WEB-INF/jsp/");
		resolver.setSuffix(".jsp");
		resolver.setOrder(1);

		return resolver;
	}
	
//	@Bean
//	public SpringTemplateEngine templateEngine() {
//	    SpringTemplateEngine templateEngine = new SpringTemplateEngine();
//	    templateEngine.setTemplateResolver(thymeleafTemplateResolver());
//	    return templateEngine;
//	}
//	 
//	@Bean
//	public ServletContextTemplateResolver thymeleafTemplateResolver() {
//	    ServletContextTemplateResolver resolver = new ServletContextTemplateResolver();
//	    resolver.setPrefix("classpath:/templates/");
//	    resolver.setSuffix(".html");
//	    resolver.setTemplateMode("HTML5");
//	    return resolver;
//	}
//	 
//	@Bean
//	public ThymeleafViewResolver thymeleafViewResolver() {
//	    ThymeleafViewResolver resolver = new ThymeleafViewResolver();
//	    resolver.setTemplateEngine(templateEngine());
//	    resolver.setOrder(2);
//	    return resolver;
//	}
	 

}