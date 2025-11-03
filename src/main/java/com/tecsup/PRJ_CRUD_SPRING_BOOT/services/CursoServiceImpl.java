package com.tecsup.PRJ_CRUD_SPRING_BOOT.services;

import com.tecsup.PRJ_CRUD_SPRING_BOOT.domain.entities.Curso;
import com.tecsup.PRJ_CRUD_SPRING_BOOT.domain.persistence.CursoDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CursoServiceImpl implements CursoService {
    @Autowired
    private CursoDao dao;

    @Override // no usages
    @Transactional
    public void grabar(Curso curso) { dao.save(curso); }

    @Override // no usages
    @Transactional
    public void eliminar(int id) { dao.deleteById(id); }

    @Override // no usages
    @Transactional(readOnly = true)
    public Curso buscar(Integer id) { return dao.findById(id).orElse( null); }

    @Override // 1 usage
    @Transactional(readOnly = true)
    public List<Curso> listar() { return (List<Curso>) dao.findAll(); }
}