package com.test_2_made002.config;

import com.test_2_made002.entity.Brand;
import com.test_2_made002.entity.Device;
import com.test_2_made002.repository.BrandRepository;
import com.test_2_made002.repository.DeviceRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner initData(BrandRepository brandRepo, DeviceRepository deviceRepo) {
        return args -> {
            if (brandRepo.count() == 0) {

                Brand dell = new Brand("DELL", "May tinh");
                Brand macbook = new Brand("APPLE", "May tinh");
                Brand acer = new Brand("ACER", "May tinh");
                brandRepo.save(dell);
                brandRepo.save(macbook);
                brandRepo.save(acer);

                deviceRepo.save(new Device("May tinh xach tay","Ma001",20000000.00, LocalDate.now(),"img1.jpg",dell,true));
                deviceRepo.save(new Device("May tinh xach tay","Ma002",10000000.00, LocalDate.now(),"img1.jpg",acer,true));
                deviceRepo.save(new Device("May tinh xach tay","Ma003",12300000.00, LocalDate.now(),"img1.jpg",dell,false));
                deviceRepo.save(new Device("May tinh xach tay","Ma004",31000000.00, LocalDate.now(),"img1.jpg",macbook,true));
            }
        };
    }
}