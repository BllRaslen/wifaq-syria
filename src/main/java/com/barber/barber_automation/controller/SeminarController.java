package com.barber.barber_automation.controller;

import com.barber.barber_automation.entity.Seminar;
import com.barber.barber_automation.service.SeminarService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/seminars")
@RequiredArgsConstructor
public class SeminarController {

    private final SeminarService seminarService;

    @PostMapping
    public Seminar createSeminar(@RequestBody Seminar seminar) {
        return seminarService.createSeminar(seminar);
    }

    @PutMapping("/{id}")
    public Seminar updateSeminar(@PathVariable Long id, @RequestBody Seminar seminar) {
        return seminarService.updateSeminar(id, seminar);
    }

    @GetMapping
    public Page<Seminar> getAllSeminars(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir) {
        return seminarService.getAllSeminars(page, size, sortBy, sortDir);
    }

    @GetMapping("/staff/{staffId}")
    public List<Seminar> getSeminarsByStaff(@PathVariable Long staffId) {
        return seminarService.getSeminarsByStaff(staffId);
    }

    @GetMapping("/{id}")
    public Seminar getSeminarById(@PathVariable Long id) {
        return seminarService.getSeminarById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteSeminar(@PathVariable Long id) {
        seminarService.deleteSeminar(id);
        return "✅ Seminar deleted successfully.";
    }
}
