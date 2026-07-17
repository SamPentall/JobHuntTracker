package org.example.jobhunttracker.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class InterviewStage {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String stage;

    private String date;

    private String feedBackNotes;

    @ManyToOne
    @JoinColumn(name = "application_id", nullable = false)
    private Application application;
}
