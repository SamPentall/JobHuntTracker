package org.example.jobhunttracker.services;

import org.example.jobhunttracker.exceptions.DuplicateResourceException;
import org.example.jobhunttracker.exceptions.ResourceNotFoundException;
import org.springframework.transaction.annotation.Transactional;
import org.example.jobhunttracker.entities.Company;
import org.example.jobhunttracker.repositories.CompanyRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompanyService {

    private final CompanyRepository companyRepository;

    public CompanyService(CompanyRepository companyRepository){
        this.companyRepository = companyRepository;
    }

    @Transactional(readOnly = true)
    public List<Company> getAll(){
        return companyRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Company getById(Long id){
        return companyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Company "+id+" not found"));
    }

    @Transactional
    public Company create(Company company){
        if (companyRepository.existsByNameIgnoreCase(company.getName())){
            throw new DuplicateResourceException("A company named" + company.getName()+ "already exists");
        }
        return companyRepository.save(company);
    }

    @Transactional
    public Company update(Long id, Company changes){
        Company existing = getById(id);
        companyRepository.findByNameIgnoreCase(changes.getName())
                .filter(other -> !other.getId().equals(id))
                .ifPresent(other -> {
                    throw new DuplicateResourceException("A company named "+changes.getId()+" already exists");
                });

        existing.setName(changes.getName());
        existing.setWebsite(changes.getWebsite());
        return existing;
    }

}
