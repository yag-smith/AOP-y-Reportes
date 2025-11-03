package com.tecsup.PRJ_CRUD_SPRING_BOOT.aop;

import com.tecsup.PRJ_CRUD_SPRING_BOOT.domain.entities.Auditoria;
import com.tecsup.PRJ_CRUD_SPRING_BOOT.domain.entities.Curso;
import com.tecsup.PRJ_CRUD_SPRING_BOOT.domain.persistence.AuditoriaDao;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Arrays;
import java.util.Calendar;

@Component
@Aspect
public class LogginAspecto {

    private Long tx;

    @Autowired
    private AuditoriaDao auditoriaDao;

    // --- MÉTODO AROUND PARA REGISTRO DE LOGS DE SERVICIOS ---
    @Around("execution(* com.tecsup.PRJ_CRUD_SPRING_BOOT.services.*ServiceImpl.*(..))")
    public Object logAround(ProceedingJoinPoint joinPoint) throws Throwable {

        Object result = null;
        Long currTime = System.currentTimeMillis();
        tx = System.currentTimeMillis();

        Logger logger = LoggerFactory.getLogger(joinPoint.getTarget().getClass());
        String metodo = "tx[" + tx + "] - " + joinPoint.getSignature().getName();

        if (joinPoint.getArgs().length > 0) {
            logger.info(metodo + "() INPUT: " + Arrays.toString(joinPoint.getArgs()));
        }

        try {
            result = joinPoint.proceed();
        } catch (Throwable e) {
            logger.error(e.getMessage());
            throw e; // relanza la excepción para no alterar el flujo
        }

        logger.info(metodo + "(): tiempo transcurrido " + (System.currentTimeMillis() - currTime) + " ms.");
        return result;
    }

    @After("execution(* com.tecsup.PRJ_CRUD_SPRING_BOOT.controllers.CursoController.guardar*(..)) || " +
            "execution(* com.tecsup.PRJ_CRUD_SPRING_BOOT.controllers.CursoController.editar*(..)) || " +
            "execution(* com.tecsup.PRJ_CRUD_SPRING_BOOT.controllers.CursoController.eliminar*(..))")
    public void auditoria(JoinPoint joinPoint) throws Throwable {

        Logger logger = LoggerFactory.getLogger(joinPoint.getTarget().getClass());
        String metodo = joinPoint.getSignature().getName();
        Integer id = null;

        if (metodo.startsWith("guardar")) {
            Object[] parametros = joinPoint.getArgs();
            Curso curso = (Curso) parametros[0];
            id = curso.getId();
        } else if (metodo.startsWith("editar")) {
            Object[] parametros = joinPoint.getArgs();
            id = (Integer) parametros[0];
        } else if (metodo.startsWith("eliminar")) {
            Object[] parametros = joinPoint.getArgs();
            id = (Integer) parametros[0];
        }

        String traza = "tx[" + tx + "] - " + metodo;
        logger.info(traza + "(): registrando auditoria...");

        // Registro en la tabla auditoria
        auditoriaDao.save(new Auditoria("cursos", id, Calendar.getInstance().getTime(), "usuario", metodo));
    }
}
