package org.example.jobhunttracker.repositories;

import org.example.jobhunttracker.entities.Application;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ApplicationRepository extends JpaRepository<Application, Long> {

    List<Application> findByCompanyId(Long companyId);

    List<Application> findByStatusIgnoreCase(String status);

}
