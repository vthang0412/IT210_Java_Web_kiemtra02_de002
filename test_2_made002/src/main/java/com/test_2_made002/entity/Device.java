package com.test_2_made002.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Device {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Device name khong duoc de trong")
    @Size(min = 5, max = 150, message = "Device name phai tu 5 den 150 ky tu")
    private String deviceName;

    @NotBlank(message = "Model code khong duoc de trong")
    private String modelCode;

    private Double price;

    @NotNull(message = "Manufacture date khong duoc de trong")
    @PastOrPresent(message = "Manufacture date khong duoc la ngay tuong lai")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate manufactureDate;

    private String productImage;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "brand_id")
    private Brand brand;

    private boolean isAvailable;

    public Device(String deviceName, String modelCode, Double price, LocalDate manufactureDate, String productImage, Brand brand, boolean isAvailable) {
        this.deviceName = deviceName;
        this.modelCode = modelCode;
        this.price = price;
        this.manufactureDate = manufactureDate;
        this.productImage = productImage;
        this.brand = brand;
        this.isAvailable = isAvailable;
    }
}
