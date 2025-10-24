package com.barber.barber_automation.service;

import com.barber.barber_automation.dto.SalonDTO;
import com.barber.barber_automation.dto.ServiceDTO;
import com.barber.barber_automation.entity.Salon;
import com.barber.barber_automation.entity.Service;
import com.barber.barber_automation.repo.SalonRepository;
import com.barber.barber_automation.repo.ServiceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@org.springframework.stereotype.Service
@RequiredArgsConstructor
public class SalonServiceManager {

    private final ServiceRepository serviceRepository;
    private final SalonRepository salonRepository;

    // 🔹 إنشاء خدمة جديدة
    public Service createService(Long salonId, Service service) {
        Salon salon = salonRepository.findById(salonId)
                .orElseThrow(() -> new RuntimeException("Salon not found with ID: " + salonId));

        service.setSalon(salon);
        service.setCreatedAt(LocalDateTime.now());
        service.setUpdatedAt(LocalDateTime.now());

        return serviceRepository.save(service);
    }

    // 🔹 تحديث خدمة
    public Service updateService(Long id, Service updated) {
        Service service = serviceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Service not found with ID: " + id));

        if (updated.getName() != null) service.setName(updated.getName());
        if (updated.getDescription() != null) service.setDescription(updated.getDescription());
        if (updated.getPrice() != null) service.setPrice(updated.getPrice());
        if (updated.getDurationInMinutes() > 0) service.setDurationInMinutes(updated.getDurationInMinutes());
        service.setActive(updated.isActive());
        service.setUpdatedAt(LocalDateTime.now());

        return serviceRepository.save(service);
    }

    // 🔹 عرض كل الخدمات (Pageable)
    public Page<Service> getAllServices(int page, int size, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("desc") ?
                Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);
        return serviceRepository.findAll(pageable);
    }

    // 🔹 عرض خدمات صالون معين
    public List<ServiceDTO> getServicesBySalon(Long salonId) {
        List<Service> services = serviceRepository.findBySalonId(salonId);
        return services.stream().map(this::convertToServiceDTO).collect(Collectors.toList());
    }

    // 🔹 دالة مساعدة لتحويل Service إلى ServiceDTO
    private ServiceDTO convertToServiceDTO(Service service) {
        ServiceDTO serviceDTO = new ServiceDTO();
        serviceDTO.setName(service.getName());
        serviceDTO.setDescription(service.getDescription());
        serviceDTO.setPrice(service.getPrice());
        serviceDTO.setDurationInMinutes(service.getDurationInMinutes());
        serviceDTO.setActive(service.isActive());
        serviceDTO.setCreatedAt(service.getCreatedAt());
        serviceDTO.setUpdatedAt(service.getUpdatedAt());

        Salon salon = service.getSalon();
        if (salon != null) {
            SalonDTO salonDTO = new SalonDTO();
            salonDTO.setId(salon.getId());
            salonDTO.setName(salon.getName());
            salonDTO.setAddress(salon.getAddress());
            salonDTO.setCity(salon.getCity());
            salonDTO.setPhone(salon.getPhone());
            salonDTO.setEmail(salon.getEmail());
            salonDTO.setDescription(salon.getDescription());
            salonDTO.setActive(salon.isActive());
            salonDTO.setCreatedAt(salon.getCreatedAt());
            salonDTO.setUpdatedAt(salon.getUpdatedAt());
            salonDTO.setOwner(null);
            serviceDTO.setSalon(salonDTO);
        }

        return serviceDTO;
    }

    // 🔹 عرض خدمة واحدة
    public Service getServiceById(Long id) {
        return serviceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Service not found"));
    }

    // 🔹 حذف خدمة
    public void deleteService(Long id) {
        if (!serviceRepository.existsById(id)) {
            throw new RuntimeException("Service not found");
        }
        serviceRepository.deleteById(id);
    }

    // 🔹 إحصائيات عامة
    public Map<String, Object> getServiceStats() {
        List<Service> all = serviceRepository.findAll();
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalServices", all.size());
        stats.put("activeServices", all.stream().filter(Service::isActive).count());
        stats.put("inactiveServices", all.stream().filter(s -> !s.isActive()).count());
        stats.put("avgPrice", all.stream()
                .map(Service::getPrice)
                .filter(Objects::nonNull)
                .mapToDouble(BigDecimal::doubleValue)
                .average()
                .orElse(0.0));
        return stats;
    }
}