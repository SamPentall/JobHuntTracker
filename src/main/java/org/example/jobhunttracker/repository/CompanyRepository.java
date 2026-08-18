package org.example.jobhunttracker.repository;

import org.example.jobhunttracker.entities.Company;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompanyRepository extends JpaRepository<Company, Long> {


}
