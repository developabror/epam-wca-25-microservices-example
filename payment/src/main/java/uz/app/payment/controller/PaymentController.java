package uz.app.payment.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payment")
public class PaymentController {
    private static final Logger log = LoggerFactory.getLogger(PaymentController.class);

    @GetMapping("/invoices")
    public ResponseEntity<?> getInvoices() {
        log.info("getting Invoices");
        return ResponseEntity.ok("invoice list[]");
    }

    @GetMapping("/paycheck")
    public ResponseEntity<?> getPaycheck() {
        log.info("getting Paycheck");
        return ResponseEntity.ok("paycheck list[]");
    }
}
