package com.tnsif.shopownerservice.config;

import com.tnsif.shopownerservice.entity.ShopOwner;
import com.tnsif.shopownerservice.repository.ShopOwnerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class ShopOwnerConfig {

    // ✅ Enable CORS (useful when connecting to a frontend app)
    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/api/**")
                        .allowedOrigins("http://localhost:3000") // change if frontend runs elsewhere
                        .allowedMethods("GET", "POST", "PUT", "DELETE")
                        .allowedHeaders("*");
            }
        };
    }

    // ✅ Insert sample data into database on startup
    @Bean
    CommandLineRunner commandLineRunner(ShopOwnerRepository repository) {
        return args -> {
            ShopOwner owner1 = new ShopOwner();
            owner1.setOwnerName("Ravi Kumar");
            owner1.setShopName("Ravi Textiles");
            owner1.setEmail("ravi@gmail.com");
            owner1.setPhoneNumber("9876543210");
            owner1.setAddress("Madurai");
            owner1.setGstNumber("GSTIN9988");
            owner1.setPassword("ravi@123");

            ShopOwner owner2 = new ShopOwner();
            owner2.setOwnerName("Divya Raj");
            owner2.setShopName("Divya Store");
            owner2.setEmail("divya@gmail.com");
            owner2.setPhoneNumber("9090909090");
            owner2.setAddress("Salem");
            owner2.setGstNumber("GSTIN5566");
            owner2.setPassword("divya@456");

            repository.save(owner1);
            repository.save(owner2);
        };
    }
}
