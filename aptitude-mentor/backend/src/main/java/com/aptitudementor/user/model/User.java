package com.aptitudementor.user.model;
import jakarta.persistence.*;import lombok.*;import java.time.Instant;import java.util.*;
@Entity @Table(name="users") @Data @Builder @NoArgsConstructor @AllArgsConstructor
public class User { @Id @GeneratedValue private UUID id; @Column(nullable=false,unique=true) private String email; @Column(name="password_hash",nullable=false) private String passwordHash; @Column(nullable=false) private String name; private String role; private String college; @Column(name="target_companies",columnDefinition="text[]") private String[] targetCompanies; @Column(name="created_at") private Instant createdAt; @Column(name="updated_at") private Instant updatedAt; @PrePersist void pre(){createdAt=Instant.now();updatedAt=Instant.now(); if(role==null) role="STUDENT";} }
