package dev.danvega.qualified;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class CreditCardProcessor implements PaymentProcessor {

    private static final Logger log = LoggerFactory.getLogger(CreditCardProcessor.class);

    @Override
    public void process() {
        log.info("Processing CreditCard Card Number");
    }
}
