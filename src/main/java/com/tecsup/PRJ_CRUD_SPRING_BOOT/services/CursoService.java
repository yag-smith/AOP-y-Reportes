package com.tecsup.PRJ_CRUD_SPRING_BOOT.services;

import com.tecsup.PRJ_CRUD_SPRING_BOOT.domain.entities.Curso;

import java.util.List;

public interface CursoService { // 3 usages 1 implementation

    public void grabar(Curso curso); // no usages 1 implementation
    public void eliminar(int id); // no usages 1 implementation
    public Curso buscar(Integer id); // no usages 1 implementation
    public List<Curso> listar(); // 1 usage 1 implementation
}