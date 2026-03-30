package com.guilhermef.br.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.guilhermef.br.entities.Aluno;
import com.guilhermef.br.repositories.AlunoRepository;


@Service
public class AlunoService {
	
	private final AlunoRepository alunoRepository;

	@Autowired
	public AlunoService(AlunoRepository alunoRepository) {
		this.alunoRepository = alunoRepository;
	}
	
	public Aluno salvarAluno(Aluno aluno) {
		return alunoRepository.save(aluno);
	}
	
	public void removerAluno(Long idAluno) {
		alunoRepository.deleteById(idAluno);
	}
	
	public List<Aluno> listarAlunos(){
		return alunoRepository.findAll();
	}
	
	public Aluno encontrarAluno(Long idAluno) {
		return alunoRepository.findById(idAluno).orElse(null);
	}
	
	public Aluno atualizarAlunoById(Long idAluno, Aluno alunoAtualizado) {
		
		Optional<Aluno>  alunoOptional = alunoRepository.findById(idAluno);
		
		if(alunoOptional.isPresent()) {
			Aluno aluno = alunoOptional.get();
			
			aluno.setNome(alunoAtualizado.getNome());
			aluno.setIdade(alunoAtualizado.getIdade());
			aluno.setGenero(alunoAtualizado.getGenero());
			aluno.setEmail(alunoAtualizado.getEmail());
			aluno.setDataNascimento(alunoAtualizado.getDataNascimento());
			aluno.setCurso(alunoAtualizado.getCurso());
			aluno.setPeriodo(alunoAtualizado.getPeriodo());
			aluno.setAtivo(alunoAtualizado.getAtivo());
			aluno.setNotaMedia(alunoAtualizado.getNotaMedia());
			aluno.setFilmeFavorito(alunoAtualizado.getFilmeFavorito());
			aluno.setSerieFavorita(alunoAtualizado.getSerieFavorita());
			aluno.setCorFavorita(alunoAtualizado.getCorFavorita());
			aluno.setComidaFavorita(alunoAtualizado.getComidaFavorita());
			aluno.setAnimalFavorito(alunoAtualizado.getAnimalFavorito());
			aluno.setNumeroFavorito(alunoAtualizado.getNumeroFavorito());
			aluno.setGithub(alunoAtualizado.getGithub());
			aluno.setLinkedin(alunoAtualizado.getLinkedin());
			
			return alunoRepository.save(aluno);
		}else {
			return null;
		}
		
	}
	
	
	
	
}
