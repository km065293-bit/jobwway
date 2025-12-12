package com.jobway.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;
import java.math.BigDecimal;
import org.hibernate.annotations.CreationTimestamp;

/**
 * Entidade que representa uma Vaga de Emprego (Job) no banco de dados.
 * O Lombok (@Data, @NoArgsConstructor, @AllArgsConstructor) gera
 * automaticamente getters, setters, construtores, toString, etc.
 */
@Entity
@Table(name = "jobs")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title; // Título da vaga

    @Column(nullable = false, length = 1000)
    private String description; // Descrição detalhada da vaga

    @Column(nullable = false)
    private String company; // Empresa que oferece a vaga

    private String location; // Localização da vaga

    // Novos campos para compatibilidade com o frontend do projeto do amigo
    @Column(name = "location_name")
    private String locationName;

    @Column(name = "location_latitude", precision = 9, scale = 6)
    private BigDecimal locationLatitude;

    @Column(name = "location_longitude", precision = 9, scale = 6)
    private BigDecimal locationLongitude;

    @Column(name = "modality")
    private String modality; // Valores esperados: Presencial | Hibrido | Remoto

    @Column(name = "seniority")
    private String seniority; // Valores esperados: Junior | Pleno | Senior

    @Column(name = "is_canadian_opportunity")
    private Boolean isCanadianOpportunity; // Flag de oportunidade canadense

    @Column(precision = 19, scale = 2)
    private BigDecimal salary; // Salário (opcional)

    @CreationTimestamp
    @Column(name = "posted_at", updatable = false, nullable = false)
    private LocalDateTime postedAt; // Data de publicação

    // Getters e Setters são gerados pelo Lombok (@Data)
}
