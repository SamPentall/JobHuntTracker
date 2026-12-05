package org.example.jobhunttracker.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String roleName;

    private String status;

    private String dateApplied;

    @Column(nullable = false, unique = true)
    private String sourceURL;

    @ManyToOne
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;


}
