package com.cademia.academiaAPI.controller;


import com.cademia.academiaAPI.entity.Aluno;
import com.cademia.academiaAPI.repository.AlunoRepository;
import com.cademia.academiaAPI.service.AlunoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/aluno")
public class AlunoController {

    private final AlunoService alunoService;

    AlunoController(AlunoService alunoService){
        this.alunoService = alunoService;
    }

    //verificada
    @PostMapping
    public Aluno postAluno(@RequestBody Aluno aluno){
        alunoService.salvarAluno(aluno);
        return aluno;
    }

    //verificada
    @GetMapping("/{id}") //por id
    public Aluno getAluno(@PathVariable String id){
        return alunoService.buscarAlunoPorId(id);
    }


    //verificada
    @GetMapping("/listar") //listar
    public List<Aluno> listarAlunos(){
        return alunoService.listAlunos();
    }

    //verificada
    @DeleteMapping("/{id}")
    public void deleteAluno(@PathVariable String id){
        alunoService.deletarPorId(id);
    }

    //verificada
    @PutMapping("/{id}")
    public void atualizar(@RequestBody Aluno alunoAtualizado, @PathVariable String id){
        alunoService.atualizarAluno(alunoAtualizado, id);
    }

    //verificada
    @GetMapping
    public List<Aluno> buscarPorNome(@RequestParam String nome){
        return alunoService.buscarNome(nome);
    }
}
