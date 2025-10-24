package com.barber.barber_automation.repo;

import com.barber.barber_automation.entity.Seminar;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SeminarRepository extends JpaRepository<Seminar, Long> {
    List<Seminar> findByStaffId(Long staffId);
    List<Seminar> findByActiveTrue();
}
