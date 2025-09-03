package dev.danvega.qualified;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AnotherPaymentController {

    private static final Logger log = LoggerFactory.getLogger(AnotherPaymentController.class);
    private PaymentProcessor paymentProcessor;

    public AnotherPaymentController(ObjectProvider<PaymentProcessor> paymentProcesser) {
        paymentProcesser.stream().forEach(pp -> {
            log.info("Payment Processor Type: " +  pp.getClass().getName());
        });
    }

}
