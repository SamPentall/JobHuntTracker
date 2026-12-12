package org.example.jobhunttracker;

import jakarta.transaction.Transactional;
import org.example.jobhunttracker.entities.Application;
import org.example.jobhunttracker.entities.Company;
import org.example.jobhunttracker.entities.InterviewStage;
import org.example.jobhunttracker.repositories.ApplicationRepository;
import org.example.jobhunttracker.repositories.CompanyRepository;
import org.example.jobhunttracker.repositories.InterviewStageRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@Transactional
public class InterviewStageRepositoryTest {

    @Autowired
    private CompanyRepository companyRepository;

    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private InterviewStageRepository interviewStageRepository;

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

    private InterviewStage buildStage(Application application, String stageName){
        InterviewStage stage = new InterviewStage();
        stage.setStage(stageName);
        stage.setApplication(application);
        return stage;
    }

    @Test
    void findByApplicationId_returnsAllStagesForThatApplication(){

        Company google = saveCompany("Google");

        Application gradSwe = applicationRepository.save(buildApplication(google, "Grad SWE", "Applied", "ExURL1"));
        Application backendDev = applicationRepository.save(buildApplication(google, "Backend Developer", "Applied", "ExURL2"));

        interviewStageRepository.save(buildStage(gradSwe, "Phone Screen"));
        interviewStageRepository.save(buildStage(gradSwe, "Technical"));
        interviewStageRepository.save(buildStage(backendDev, "Phone Screen"));

        List<InterviewStage> result = interviewStageRepository.findByApplicationId(gradSwe.getId());

        assertEquals(2, result.size());
        assertTrue(result.stream().allMatch(s -> s.getApplication().getId().equals(gradSwe.getId())));
    }
}
