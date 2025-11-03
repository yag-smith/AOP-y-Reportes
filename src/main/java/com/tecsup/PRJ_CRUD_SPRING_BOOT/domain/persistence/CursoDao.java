package com.tecsup.PRJ_CRUD_SPRING_BOOT.domain.persistence;


import com.tecsup.PRJ_CRUD_SPRING_BOOT.domain.entities.Curso;
import org.springframework.data.repository.CrudRepository;

public interface CursoDao extends CrudRepository<Curso, Integer> { // 2 usages
}