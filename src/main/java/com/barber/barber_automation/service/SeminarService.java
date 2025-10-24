package com.barber.barber_automation.service;

import com.barber.barber_automation.entity.Seminar;
import com.barber.barber_automation.repo.SeminarRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
@RequiredArgsConstructor
public class SeminarService {

    private final SeminarRepository seminarRepository;

    public Seminar createSeminar(Seminar seminar) {
        seminar.setCreatedAt(LocalDateTime.now());
        seminar.setUpdatedAt(LocalDateTime.now());
        return seminarRepository.save(seminar);
    }

    public Seminar updateSeminar(Long id, Seminar updated) {
        Seminar seminar = seminarRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Seminar not found"));

        if (updated.getName() != null) seminar.setName(updated.getName());
        if (updated.getDescription() != null) seminar.setDescription(updated.getDescription());
        if (updated.getPrice() != null) seminar.setPrice(updated.getPrice());
        if (updated.getDurationInMinutes() > 0) seminar.setDurationInMinutes(updated.getDurationInMinutes());
        seminar.setActive(updated.isActive());
        seminar.setUpdatedAt(LocalDateTime.now());


        return seminarRepository.save(seminar);
    }

    public Page<Seminar> getAllSeminars(int page, int size, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("desc") ?
                Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return seminarRepository.findAll(pageable);
    }

    public List<Seminar> getSeminarsByStaff(Long staffId) {
        return seminarRepository.findByStaffId(staffId);
    }

    public Seminar getSeminarById(Long id) {
        return seminarRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Seminar not found"));
    }

    public void deleteSeminar(Long id) {
        if (!seminarRepository.existsById(id)) {
            throw new RuntimeException("Seminar not found");
        }
        seminarRepository.deleteById(id);
    }
}
