package com.test_2_made002.controller;

import com.test_2_made002.entity.Brand;
import com.test_2_made002.entity.Device;
import com.test_2_made002.repository.BrandRepository;
import com.test_2_made002.repository.DeviceRepository;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class DeviceController {

    private final DeviceRepository deviceRepo;
    private final BrandRepository brandRepo;

    public DeviceController(DeviceRepository deviceRepo, BrandRepository brandRepo) {
        this.deviceRepo = deviceRepo;
        this.brandRepo = brandRepo;
    }

    @GetMapping("/devices")
    public String deviceList(@RequestParam(defaultValue = "0") int page,
                             @RequestParam(defaultValue = "deviceName") String sortField,
                             @RequestParam(defaultValue = "asc") String sortDir,
                             Model model) {
        int size = 3;

        Sort sort = sortDir.equals("asc")
                ? Sort.by(sortField).ascending()
                : Sort.by(sortField).descending();

        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Device> devicePage = deviceRepo.findAll(pageable);

        model.addAttribute("devicesList", devicePage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", devicePage.getTotalPages());
        model.addAttribute("sortField", sortField);
        model.addAttribute("sortDir", sortDir);

        return "device-list";
    }

    @GetMapping("/devices/add")
    public String showAddForm(Model model) {
        model.addAttribute("device", new Device());
        model.addAttribute("brands", brandRepo.findAll());
        return "device-add";
    }

    @PostMapping("/devices/add")
    public String save(@Valid @ModelAttribute("device") Device device,
                       BindingResult result,
                       @RequestParam("brandId") Long brandId,
                       Model model) {
        if (result.hasErrors()) {
            model.addAttribute("brands", brandRepo.findAll());
            return "device-add";
        }

        Brand brand = brandRepo.findById(brandId).orElse(null);
        device.setBrand(brand);
        deviceRepo.save(device);

        return "redirect:/devices";
    }

    @PostMapping("/devices/delete/{id}")
    public String deleteDevice(@PathVariable Long id, RedirectAttributes ra) {
        if (!deviceRepo.existsById(id)) {
            ra.addFlashAttribute("error", "Khong tim thay device can xoa");
            return "redirect:/devices";
        }

        deviceRepo.deleteById(id);
        ra.addFlashAttribute("msg", "Da xoa thanh cong");
        return "redirect:/devices";
    }
}
