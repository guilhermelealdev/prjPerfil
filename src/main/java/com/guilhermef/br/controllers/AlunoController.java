package com.guilhermef.br.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.guilhermef.br.entities.Aluno;
import com.guilhermef.br.services.AlunoService;

@RestController
@RequestMapping("/aluno")
public class AlunoController {

	private final AlunoService alunoService;

	@Autowired
	public AlunoController(AlunoService alunoService) {
		this.alunoService = alunoService;
	}
	
	@PostMapping("/salvar")
	public Aluno salvarAluno(@RequestBody Aluno aluno) {
		return alunoService.salvarAluno(aluno);
	}
	
	@DeleteMapping("/deletar/{idAluno}")
	public void deletarAluno(@PathVariable Long idAluno) {
		alunoService.removerAluno(idAluno);
	}
	
	@GetMapping("/{idAluno}")
	public Aluno encontrarAluno(@PathVariable Long idAluno) {
		return alunoService.encontrarAluno(idAluno);
	}
	
	@GetMapping
	public List<Aluno> listarAlunos(){
		return alunoService.listarAlunos();
	}
	
	@PutMapping("/atualizar/{idAluno}")
	public ResponseEntity<Aluno> AtualizarAluno(@PathVariable Long idAluno, @RequestBody Aluno aluno) {
		Aluno atualizado =alunoService.atualizarAlunoById(idAluno, aluno);
		
		if (atualizado != null) {
			return ResponseEntity.ok(atualizado);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	
	
	
	
}
