package uz.app.sellermanagement.controller;

import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/seller")
public class SellerController {
    @GetMapping("/info")
    public ResponseEntity<?> getInfo(){
        return ResponseEntity.ok("seller info");
    }

    @GetMapping("/dashboard")
    public ResponseEntity<?> getDashboard(){
        return ResponseEntity.ok("seller dashboard");
    }

    @GetMapping("/products")
    public ResponseEntity<?> getProducts(){
        return ResponseEntity.ok("seller products");
    }
}
