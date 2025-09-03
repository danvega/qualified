package dev.danvega.qualified;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BeanController {

    private static final Logger log = LoggerFactory.getLogger(BeanController.class);
    private BeanFactory beanFactory;

    public BeanController(BeanFactory beanFactory) {
        this.beanFactory = beanFactory;
    }

    @GetMapping
    public String hello() {
        var bean = beanFactory.getBean("venmoProcessor");
        boolean isSingleton = beanFactory.isSingleton("venmoProcessor");
        log.info("bean: {}", bean);
        log.info("isSingleton: {}", isSingleton);
        log.info("type: {}", beanFactory.getType("venmoProcessor"));
        return bean.toString();
    }

}
