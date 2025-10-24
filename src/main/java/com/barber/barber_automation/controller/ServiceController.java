package com.barber.barber_automation.controller;

import com.barber.barber_automation.dto.ServiceDTO;
import com.barber.barber_automation.entity.Service;
import com.barber.barber_automation.service.SalonServiceManager;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/services")
@RequiredArgsConstructor
public class ServiceController {

    private final SalonServiceManager serviceManager;

    // 🟢 إنشاء خدمة جديدة داخل صالون
    @PostMapping("/salon/{salonId}")
    public Service createService(@PathVariable Long salonId, @RequestBody Service service) {
        return serviceManager.createService(salonId, service);
    }

    // 🟢 تحديث خدمة
    @PutMapping("/{id}")
    public Service updateService(@PathVariable Long id, @RequestBody Service service) {
        return serviceManager.updateService(id, service);
    }

    // 🟢 عرض كل الخدمات (Pageable)
    @GetMapping
    public Page<Service> getAllServices(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir) {
        return serviceManager.getAllServices(page, size, sortBy, sortDir);
    }

    // 🟢 عرض الخدمات حسب الصالون
    @GetMapping("/salon/{salonId}")
    public List<ServiceDTO> getServicesBySalon(@PathVariable Long salonId) {
        return serviceManager.getServicesBySalon(salonId);
    }

    // 🟢 عرض خدمة واحدة
    @GetMapping("/{id}")
    public Service getServiceById(@PathVariable Long id) {
        return serviceManager.getServiceById(id);
    }

    // 🟢 حذف خدمة
    @DeleteMapping("/{id}")
    public String deleteService(@PathVariable Long id) {
        serviceManager.deleteService(id);
        return "Service deleted successfully.";
    }

    // 🟢 إحصائيات الخدمات
    @GetMapping("/stats")
    public Map<String, Object> getServiceStats() {
        return serviceManager.getServiceStats();
    }
}