package dev.danvega.qualified;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@PaymentProcessorQualifier(PaymentType.VENMO)
public class VenmoProcessor implements PaymentProcessor {

    private static final Logger log = LoggerFactory.getLogger(VenmoProcessor.class);

    @Override
    public void process() {
        log.info("Processing Venmo Payment");
    }

}
