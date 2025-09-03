package dev.danvega.qualified;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PaymentController {

    private static final Logger log = LoggerFactory.getLogger(PaymentController.class);
    private PaymentProcessor paymentProcessor;

    // injection point with qualified bean name
    public PaymentController(@PaymentProcessorQualifier(PaymentType.VENMO) PaymentProcessor paymentProcessor) {
        this.paymentProcessor = paymentProcessor;
    }
}
