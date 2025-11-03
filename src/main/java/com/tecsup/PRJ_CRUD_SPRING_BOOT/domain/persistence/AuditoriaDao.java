package com.tecsup.PRJ_CRUD_SPRING_BOOT.domain.persistence;

import com.tecsup.PRJ_CRUD_SPRING_BOOT.domain.entities.Auditoria;
import org.springframework.data.repository.CrudRepository;

public interface AuditoriaDao extends CrudRepository<Auditoria, Integer> {
}