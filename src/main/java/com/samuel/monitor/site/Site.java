package com.samuel.monitor.site;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "sites")
public class Site {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String domain;

    @Column(nullable = false)
    private boolean verified = false;

    @Column(nullable = false, unique = true)
    private String verificationToken;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    protected Site() {
        // JPA exige un constructor vacío para poder crear objetos al leer de la base
    }

    public Site(String domain) {
        this.domain = domain;
        this.verificationToken = UUID.randomUUID().toString();
        this.createdAt = Instant.now();
    }

    public Long getId() { return id; }
    public String getDomain() { return domain; }
    public boolean isVerified() { return verified; }
    public String getVerificationToken() { return verificationToken; }
    public Instant getCreatedAt() { return createdAt; }

    public void markVerified() { this.verified = true; }
}