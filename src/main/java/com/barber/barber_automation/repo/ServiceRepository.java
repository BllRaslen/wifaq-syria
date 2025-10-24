package com.barber.barber_automation.repo;

import com.barber.barber_automation.entity.Service;
import com.barber.barber_automation.entity.Salon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ServiceRepository extends JpaRepository<Service, Long> {
    List<Service> findBySalon(Salon salon);
    List<Service> findBySalonId(Long salonId);
    List<Service> findByActiveTrue();
}
