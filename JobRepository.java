package com.jobway.backend.repository;

import com.jobway.backend.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositório JPA para a entidade Job.
 * O Spring Data JPA fornece automaticamente métodos CRUD (Create, Read, Update, Delete)
 * sem a necessidade de escrever a implementação.
 */
@Repository
public interface JobRepository extends JpaRepository<Job, Long> {
    // Métodos de consulta personalizados podem ser adicionados aqui,
    // mas os métodos básicos (save, findById, findAll, delete) já estão disponíveis.
}
