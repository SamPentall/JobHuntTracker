package org.example.jobhunttracker.repositories;

import org.example.jobhunttracker.entities.InterviewStage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InterviewStageRepository extends JpaRepository<InterviewStage, Long> {

    List<InterviewStage> findByApplicationId(Long applicationId);

}
