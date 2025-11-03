package com.tecsup.PRJ_CRUD_SPRING_BOOT.controllers;

import com.tecsup.PRJ_CRUD_SPRING_BOOT.domain.entities.Curso;
import com.tecsup.PRJ_CRUD_SPRING_BOOT.services.CursoService;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;

import java.util.Map;

@Controller
@SessionAttributes("curso")
public class CursoController {

    @Autowired
    private CursoService cursoService;

    @RequestMapping(value = {"/listar"}, method = RequestMethod.GET)
    public String listar(Model model) {
        model.addAttribute( "cursos", cursoService.listar());
        return "listar";
    }

    @RequestMapping(value = "/form")
    public String crear(Map<String, Object> model) {
        Curso curso = new Curso();
        model.put("curso", curso);
        return "form";
    }

    @RequestMapping(value = "/form", method = RequestMethod.POST)
    public String guardar(@Valid Curso curso, BindingResult result, Model model, SessionStatus status) {
        if (result.hasErrors()) {
            return "form";
        }

        cursoService.grabar(curso);
        status.setComplete();
        return "redirect:/listar";
    }

    //Para editar
    @RequestMapping(value = "/form/{id}")
    public String editar(@PathVariable(value = "id") Integer id, Map<String, Object> model) {
        Curso curso = null;

        if (id > 0) {
            curso = cursoService.buscar(id);
        }

        if (curso == null) {
            return "redirect:/listar";
        }

        model.put("curso", curso);
        return "form";
    }

    //Eliminar
    @RequestMapping(value = "/eliminar/{id}")
    public String eliminar(@PathVariable(value = "id") Integer id) {
        if (id > 0) {
            cursoService.eliminar(id);
        }
        return "redirect:/listar";
    }

    //Ver
    @RequestMapping(value = "/ver")
    public String ver(Model model) {
        model.addAttribute("cursos", cursoService.listar());
        model.addAttribute("titulo",   "Lista de Cursos");

        return "curso/ver";
    }
}