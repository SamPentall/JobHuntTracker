package org.example.jobhunttracker.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Contact {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;

    private String lastName;

    private String roleName;

    @Column(nullable = false)
    private String contact;

    @ManyToOne
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;
}
