package br.com.fatec.p2_gestao_alunos.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import br.com.fatec.p2_gestao_alunos.models.Curso;
import br.com.fatec.p2_gestao_alunos.repositories.CursoRepository;

@Controller
public class CursoController {

    @Autowired
    private CursoRepository cursoRepo;

    @GetMapping("/cursos")
    public ModelAndView listarCursos() {
        ModelAndView mv = new ModelAndView("cursos/lista");
        mv.addObject("cursos", cursoRepo.findAll());
        return mv;
    }

    @GetMapping("/cursos/novo")
    public ModelAndView novoCurso() {
        ModelAndView mv = new ModelAndView("cursos/formulario");
        mv.addObject("curso", new Curso());
        return mv;
    }

    @PostMapping("/cursos/salvar")
    public String salvarCurso(Curso curso) {
        cursoRepo.save(curso);
        return "redirect:/cursos";
    }
}