package uz.app.sellermanagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
public class SellerManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(SellerManagementApplication.class, args);
    }

}
