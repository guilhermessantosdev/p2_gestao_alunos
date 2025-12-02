package br.com.fatec.p2_gestao_alunos.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import br.com.fatec.p2_gestao_alunos.models.Aluno;
import br.com.fatec.p2_gestao_alunos.repositories.AlunoRepository;
import br.com.fatec.p2_gestao_alunos.repositories.CursoRepository;

@Controller
public class AlunoController {

    @Autowired
    private AlunoRepository alunoRepo;

    @Autowired
    private CursoRepository cursoRepo;

    @GetMapping("/alunos")
    public ModelAndView listarAlunos() {
        ModelAndView mv = new ModelAndView("alunos/lista");
        mv.addObject("alunos", alunoRepo.findAll());
        return mv;
    }

    @GetMapping("/alunos/novo")
    public ModelAndView novoAluno() {
        ModelAndView mv = new ModelAndView("alunos/formulario");
        mv.addObject("aluno", new Aluno());
        mv.addObject("listaCursos", cursoRepo.findAll()); 
        return mv;
    }

    @PostMapping("/alunos/salvar")
    public String salvarAluno(Aluno aluno) {
        alunoRepo.save(aluno);
        return "redirect:/alunos";
    }
}