package com.barber.barber_automation.controller;

import com.barber.barber_automation.dto.SalonDTO;
import com.barber.barber_automation.service.SalonService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/salons")
@RequiredArgsConstructor
public class SalonController {

    private final SalonService salonService;

    @PostMapping
    public ResponseEntity<SalonDTO> createSalon(@RequestBody SalonDTO salonDTO) {
        SalonDTO createdSalon = salonService.createSalon(salonDTO);
        return ResponseEntity.ok(createdSalon);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SalonDTO> updateSalon(@PathVariable Long id, @RequestBody SalonDTO salonDTO) {
        SalonDTO updatedSalon = salonService.updateSalon(id, salonDTO);
        return ResponseEntity.ok(updatedSalon);
    }

    @PatchMapping("/{id}/toggle-activation")
    public ResponseEntity<SalonDTO> toggleSalonActivation(@PathVariable Long id) {
        return ResponseEntity.ok(salonService.toggleSalonActivation(id));
    }

    @GetMapping("/{id}")
    public ResponseEntity<SalonDTO> getSalonById(@PathVariable Long id) {
        SalonDTO salon = salonService.getSalonById(id);
        return ResponseEntity.ok(salon);
    }

    @GetMapping
    public ResponseEntity<Page<SalonDTO>> getAllSalons(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir) {
        Page<SalonDTO> salons = salonService.getAllSalons(page, size, sortBy, sortDir);
        return ResponseEntity.ok(salons);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSalon(@PathVariable Long id) {
        salonService.deleteSalon(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getSalonStats() {
        return ResponseEntity.ok(salonService.getSalonStats());
    }
}