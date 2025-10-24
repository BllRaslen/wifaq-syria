package com.barber.barber_automation.service;

import com.barber.barber_automation.dto.AdminDTO;
import com.barber.barber_automation.dto.SalonDTO;
import com.barber.barber_automation.entity.Admin;
import com.barber.barber_automation.entity.Salon;
import com.barber.barber_automation.repo.SalonRepository;
import com.barber.barber_automation.repo.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class SalonService {

    private final SalonRepository salonRepository;
    private final UserRepository userRepository;

    @Transactional
    public SalonDTO createSalon(SalonDTO salonDTO) {
        Admin admin = getCurrentAdmin();
        Salon salon = toEntity(salonDTO);
        salon.setOwner(admin);
        salon.setCreatedAt(LocalDateTime.now());
        salon.setUpdatedAt(LocalDateTime.now());
        return toDTO(salonRepository.save(salon));
    }

    @Transactional
    public SalonDTO updateSalon(Long id, SalonDTO updatedSalonDTO) {
        Salon salon = salonRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Salon not found"));
        updateEntityFromDTO(salon, updatedSalonDTO);
        salon.setUpdatedAt(LocalDateTime.now());
        return toDTO(salonRepository.save(salon));
    }

    @Transactional
    public SalonDTO toggleSalonActivation(Long id) {
        Salon salon = salonRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Salon not found"));
        salon.setActive(!salon.isActive()); // تبديل الحالة
        salon.setUpdatedAt(LocalDateTime.now());
        return toDTO(salonRepository.save(salon));
    }

    @Transactional(readOnly = true)
    public Page<SalonDTO> getAllSalons(int page, int size, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("desc") ?
                Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return salonRepository.findAll(pageable).map(this::toDTO);
    }

    @Transactional(readOnly = true)
    public SalonDTO getSalonById(Long id) {
        Salon salon = salonRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Salon not found"));
        return toDTO(salon);
    }

    @Transactional
    public void deleteSalon(Long id) {
        if (!salonRepository.existsById(id)) {
            throw new RuntimeException("Salon not found");
        }
        salonRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public Map<String, Object> getSalonStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalSalons", salonRepository.count());
        stats.put("activeSalons", salonRepository.countByActiveTrue());
        stats.put("inactiveSalons", salonRepository.countByActiveFalse());
        return stats;
    }

    private Admin getCurrentAdmin() {
        String email = ((UserDetails) SecurityContextHolder.getContext()
                .getAuthentication().getPrincipal()).getUsername();
        return (Admin) userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Admin not found: " + email));
    }

    private Salon toEntity(SalonDTO dto) {
        Salon salon = new Salon();
        salon.setName(dto.getName());
        salon.setAddress(dto.getAddress());
        salon.setCity(dto.getCity());
        salon.setPhone(dto.getPhone());
        salon.setEmail(dto.getEmail());
        salon.setDescription(dto.getDescription());
        salon.setActive(dto.isActive());
        return salon;
    }

    private void updateEntityFromDTO(Salon salon, SalonDTO dto) {
        salon.setName(dto.getName());
        salon.setAddress(dto.getAddress());
        salon.setCity(dto.getCity());
        salon.setPhone(dto.getPhone());
        salon.setEmail(dto.getEmail());
        salon.setDescription(dto.getDescription());
        salon.setActive(dto.isActive());
    }

    private SalonDTO toDTO(Salon salon) {
        SalonDTO dto = new SalonDTO();
        dto.setId(salon.getId());
        dto.setName(salon.getName());
        dto.setAddress(salon.getAddress());
        dto.setCity(salon.getCity());
        dto.setPhone(salon.getPhone());
        dto.setEmail(salon.getEmail());
        dto.setDescription(salon.getDescription());
        dto.setActive(salon.isActive());
        dto.setCreatedAt(salon.getCreatedAt());
        dto.setUpdatedAt(salon.getUpdatedAt());

        if (salon.getOwner() != null) {
            AdminDTO adminDTO = new AdminDTO();
            adminDTO.setId(salon.getOwner().getId());
            adminDTO.setFirstName(salon.getOwner().getFirstName());
            adminDTO.setLastName(salon.getOwner().getLastName());
            adminDTO.setEmail(salon.getOwner().getEmail());
            adminDTO.setPhone(salon.getOwner().getPhone());
            adminDTO.setPositionTitle(salon.getOwner().getPositionTitle());
            adminDTO.setOfficePhone(salon.getOwner().getOfficePhone());
            adminDTO.setNotes(salon.getOwner().getNotes());
            dto.setOwner(adminDTO);
        }
        return dto;
    }
}