package com.test_2_made002.repository;

import com.test_2_made002.entity.Device;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeviceRepository extends JpaRepository<Device,Long> {
    Page<Device> findByDeviceNameContainingIgnoreCase(String deviceName, Pageable pageable);

}
