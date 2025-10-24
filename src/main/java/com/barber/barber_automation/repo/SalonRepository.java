package com.barber.barber_automation.repo;

import com.barber.barber_automation.entity.Salon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SalonRepository extends JpaRepository<Salon, Long> {
    long countByActiveTrue();
    long countByActiveFalse();
}

