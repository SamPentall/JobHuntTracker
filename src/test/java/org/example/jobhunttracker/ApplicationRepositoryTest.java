package org.example.jobhunttracker;

import jakarta.transaction.Transactional;
import org.example.jobhunttracker.entities.Application;
import org.example.jobhunttracker.entities.Company;
import org.example.jobhunttracker.repositories.ApplicationRepository;
import org.example.jobhunttracker.repositories.CompanyRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
public class ApplicationRepositoryTest {

    @Autowired
    private CompanyRepository companyRepository;

    @Autowired
    private ApplicationRepository applicationRepository;

    private Company saveCompany(String name){
        Company company = new Company();
        company.setName(name);
        return companyRepository.save(company);
    }

    private Application buildApplication(Company company, String role, String status, String sourceUrl){
        Application application = new Application();
        application.setRoleName(role);
        application.setStatus(status);
        application.setSourceURL(sourceUrl);
        application.setCompany(company);
        return application;
    }

    @Test
    void findByCompanyId_returnsOnlyThatCompantiesApplications(){
        Company google = saveCompany("Google");
        Company amazon = saveCompany("Amazon");

        applicationRepository.save(buildApplication(google, "Grad SWE", "Applied", "ExURL1"));
        applicationRepository.save(buildApplication(google, "backend developer", "applied", "ExURL2"));
        applicationRepository.save(buildApplication(amazon, "Grad SWE", "applied", "ExURL3"));

        List<Application> result = applicationRepository.findByCompanyId(google.getId());

        assertEquals(2, result.size());
        assertTrue(result.stream().allMatch(a -> a.getCompany().getId().equals(google.getId())));
    }

    @Test
    void duplicateSourceUrlIsRejected(){
        Company google = saveCompany("Google");
        applicationRepository.saveAndFlush(buildApplication(google, "Graduate SWE", "Applied", "https://example.com/1"));

        Application duplicate = buildApplication(google, "Backend Developer", "Applied", "https://example.com/1");

        assertThrows(DataIntegrityViolationException.class,
                () -> applicationRepository.saveAndFlush(duplicate));

    }

    @Test
    void findByStatusIgnoreCaseTest(){
        Company google = saveCompany("Google");
        Company amazon = saveCompany("Amazon");

        applicationRepository.save(buildApplication(google, "Grad SWE", "test", "ExURL1"));
        applicationRepository.save(buildApplication(google, "backend developer", "TEST", "ExURL2"));
        applicationRepository.save(buildApplication(amazon, "Grad SWE", "Test", "ExURL3"));
        applicationRepository.save(buildApplication(amazon, "Grad SWE", "fakeOut", "ExURL4"));

        List<Application> result = applicationRepository.findByStatusIgnoreCase("test");

        assertEquals(3, result.size());
    }

}
