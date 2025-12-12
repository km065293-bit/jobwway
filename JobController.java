package com.jobway.backend.controller;

import com.jobway.backend.entity.Job;
import com.jobway.backend.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

/**
 * Controller REST para gerenciar as Vagas de Emprego (Jobs).
 * Expõe endpoints para operações CRUD básicas.
 */
@RestController
@RequestMapping("/jobs") // O prefixo /api já está configurado no application.properties
public class JobController {

    @Autowired
    private JobRepository jobRepository;

    /**
     * Endpoint para criar uma nova vaga.
     * @param job A entidade Job a ser salva.
     * @return A entidade Job salva com o ID gerado.
     */
    @PostMapping
    public ResponseEntity<JobResponseDto> createJob(@Valid @RequestBody JobRequestDto dto) {
        Job job = new Job();
        job.setTitle(dto.getTitle());
        job.setDescription(dto.getDescription());
        job.setCompany(dto.getCompany());
        job.setLocation(dto.getLocation());
        job.setSalary(dto.getSalary());
        // Novos campos
        job.setLocationName(dto.getLocationName());
        job.setLocationLatitude(dto.getLocationLatitude());
        job.setLocationLongitude(dto.getLocationLongitude());
        job.setModality(dto.getModality());
        job.setSeniority(dto.getSeniority());
        job.setIsCanadianOpportunity(dto.getIsCanadianOpportunity());
        Job savedJob = jobRepository.save(job);
        return new ResponseEntity<>(toResponseDto(savedJob), HttpStatus.CREATED);
    }

    /**
     * Endpoint para listar todas as vagas.
     * @return Uma lista de todas as vagas.
     */
    @GetMapping
    public ResponseEntity<List<JobResponseDto>> getAllJobs() {
        List<Job> jobs = jobRepository.findAll();
        List<JobResponseDto> dtos = jobs.stream().map(this::toResponseDto).toList();
        return new ResponseEntity<>(dtos, HttpStatus.OK);
    }

    /**
     * Endpoint para buscar uma vaga por ID.
     * @param id O ID da vaga.
     * @return A vaga encontrada ou 404 NOT FOUND.
     */
    @GetMapping("/{id}")
    public ResponseEntity<JobResponseDto> getJobById(@PathVariable Long id) {
        return jobRepository.findById(id)
                .map(job -> new ResponseEntity<>(toResponseDto(job), HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // Outros métodos (PUT, DELETE) podem ser adicionados, mas estes já demonstram a conexão.

    // DTOs para request/response
    public static class JobRequestDto {
        @NotBlank
        private String title;
        @NotBlank
        @Size(max = 1000)
        private String description;
        @NotBlank
        private String company;
        private String location;
        @DecimalMin(value = "0.0", inclusive = false, message = "Salary must be greater than 0")
        private BigDecimal salary;
        // Novos campos opcionais
        private String locationName;
        @Digits(integer = 3, fraction = 6)
        private BigDecimal locationLatitude;
        @Digits(integer = 3, fraction = 6)
        private BigDecimal locationLongitude;
        @Pattern(regexp = "^(Presencial|Hibrido|Remoto)$", message = "modality must be Presencial, Hibrido or Remoto")
        private String modality;
        @Pattern(regexp = "^(Junior|Pleno|Senior)$", message = "seniority must be Junior, Pleno or Senior")
        private String seniority;
        private Boolean isCanadianOpportunity;
        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
        public String getCompany() { return company; }
        public void setCompany(String company) { this.company = company; }
        public String getLocation() { return location; }
        public void setLocation(String location) { this.location = location; }
        public BigDecimal getSalary() { return salary; }
        public void setSalary(BigDecimal salary) { this.salary = salary; }
        public String getLocationName() { return locationName; }
        public void setLocationName(String locationName) { this.locationName = locationName; }
        public BigDecimal getLocationLatitude() { return locationLatitude; }
        public void setLocationLatitude(BigDecimal locationLatitude) { this.locationLatitude = locationLatitude; }
        public BigDecimal getLocationLongitude() { return locationLongitude; }
        public void setLocationLongitude(BigDecimal locationLongitude) { this.locationLongitude = locationLongitude; }
        public String getModality() { return modality; }
        public void setModality(String modality) { this.modality = modality; }
        public String getSeniority() { return seniority; }
        public void setSeniority(String seniority) { this.seniority = seniority; }
        public Boolean getIsCanadianOpportunity() { return isCanadianOpportunity; }
        public void setIsCanadianOpportunity(Boolean isCanadianOpportunity) { this.isCanadianOpportunity = isCanadianOpportunity; }
    }

    public static class JobResponseDto {
        private Long id;
        private String title;
        private String description;
        private String company;
        private String location;
        private BigDecimal salary;
        private java.time.LocalDateTime postedAt;
        // Novos campos
        private String locationName;
        private BigDecimal locationLatitude;
        private BigDecimal locationLongitude;
        private String modality;
        private String seniority;
        private Boolean isCanadianOpportunity;
        public Long getId() { return id; }
        public String getTitle() { return title; }
        public String getDescription() { return description; }
        public String getCompany() { return company; }
        public String getLocation() { return location; }
        public BigDecimal getSalary() { return salary; }
        public java.time.LocalDateTime getPostedAt() { return postedAt; }
        public String getLocationName() { return locationName; }
        public BigDecimal getLocationLatitude() { return locationLatitude; }
        public BigDecimal getLocationLongitude() { return locationLongitude; }
        public String getModality() { return modality; }
        public String getSeniority() { return seniority; }
        public Boolean getIsCanadianOpportunity() { return isCanadianOpportunity; }
        public void setId(Long id) { this.id = id; }
        public void setTitle(String title) { this.title = title; }
        public void setDescription(String description) { this.description = description; }
        public void setCompany(String company) { this.company = company; }
        public void setLocation(String location) { this.location = location; }
        public void setSalary(BigDecimal salary) { this.salary = salary; }
        public void setPostedAt(java.time.LocalDateTime postedAt) { this.postedAt = postedAt; }
        public void setLocationName(String locationName) { this.locationName = locationName; }
        public void setLocationLatitude(BigDecimal locationLatitude) { this.locationLatitude = locationLatitude; }
        public void setLocationLongitude(BigDecimal locationLongitude) { this.locationLongitude = locationLongitude; }
        public void setModality(String modality) { this.modality = modality; }
        public void setSeniority(String seniority) { this.seniority = seniority; }
        public void setIsCanadianOpportunity(Boolean isCanadianOpportunity) { this.isCanadianOpportunity = isCanadianOpportunity; }
    }

    private JobResponseDto toResponseDto(Job job) {
        JobResponseDto resp = new JobResponseDto();
        resp.setId(job.getId());
        resp.setTitle(job.getTitle());
        resp.setDescription(job.getDescription());
        resp.setCompany(job.getCompany());
        resp.setLocation(job.getLocation());
        resp.setSalary(job.getSalary());
        resp.setPostedAt(job.getPostedAt());
        // Novos campos
        resp.setLocationName(job.getLocationName());
        resp.setLocationLatitude(job.getLocationLatitude());
        resp.setLocationLongitude(job.getLocationLongitude());
        resp.setModality(job.getModality());
        resp.setSeniority(job.getSeniority());
        resp.setIsCanadianOpportunity(job.getIsCanadianOpportunity());
        return resp;
    }
}
