package com.example.job.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Nationalized;

@Getter
@Setter
@Entity
@Table(name = "company")
public class Company {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "company_id", nullable = false)
    private Integer id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User users;

    @Nationalized
    @Column(name = "company_name", nullable = false, length = 150)
    private String companyName;

    @Nationalized
    @Column(name = "address")
    private String address;

    @Nationalized
    @Column(name = "website", length = 150)
    private String website;

    @Nationalized
    @Lob
    @Column(name = "description")
    private String description;

    @Column(name = "img")
    private byte[] img;

}