package dev.danvega.qualified;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import java.util.Arrays;

@SpringBootApplication
public class Application {

    private static final Logger log = LoggerFactory.getLogger(Application.class);

	public static void main(String[] args) {
        ConfigurableApplicationContext applicationContext = SpringApplication.run(Application.class, args);

        log.info("Application Bean: {}", applicationContext.getBean("application"));
        log.info("Application Bean: {}", applicationContext.isSingleton("application"));
        log.info("Server Port: {}",applicationContext.getEnvironment().getProperty("spring.application.name"));
        log.info("Application Name: {}",applicationContext.getApplicationName());

        CreditCardProcessor creditCardProcessor = applicationContext.getBean("creditCardProcessor", CreditCardProcessor.class);
        log.info("Credit card processor: {}", creditCardProcessor);
        log.info("Bean Definition Count: {}", applicationContext.getBeanDefinitionCount());

        for(String beanName : applicationContext.getBeanDefinitionNames()) {
            log.info(beanName);
        };
    }

}
