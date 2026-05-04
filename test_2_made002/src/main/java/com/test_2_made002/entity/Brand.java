package com.test_2_made002.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Brand {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;

    @OneToMany(mappedBy = "brand",cascade = CascadeType.ALL)
    private List<Device> devices;

    public Brand(String name, String description) {
        this.name = name;
        this.description = description;
    }
}
