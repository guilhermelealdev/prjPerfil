package com.guilhermef.br.entities;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="tb_alunos")
public class Aluno {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long idAluno;
	
	private String nome;
	private int idade;
	private String genero;
	private String email;
	private String telefone;
	private LocalDate dataNascimento;
	private String curso;
	private String periodo;
	private boolean ativo;
	private double notaMedia;
	private String filmeFavorito;
	private String serieFavorita;
	private String corFavorita;
	private String comidaFavorita;
	private String animalFavorito;
	private String musicaFavorita;
	private String numeroFavorito;
	private String github;
	private String linkedin;
	
	
	public Aluno() {
		
	}
	
	public Aluno(Long idAluno, String nome, int idade, String genero, String email, String telefone,
			LocalDate dataNascimento, String curso, String periodo, boolean ativo, double notaMedia,
			String filmeFavorito, String serieFavorita, String corFavorita, String comidaFavorita, String animalFavorito,
			String musicaFavorita, String numeroFavorito, String github, String linkedin) {
		this.idAluno = idAluno;
		this.nome = nome;
		this.idade = idade;
		this.genero = genero;
		this.email = email;
		this.telefone = telefone;
		this.dataNascimento = dataNascimento;
		this.curso = curso;
		this.periodo = periodo;
		this.ativo = ativo;
		this.notaMedia = notaMedia;
		this.filmeFavorito = filmeFavorito;
		this.serieFavorita = serieFavorita;
		this.corFavorita = corFavorita;
		this.comidaFavorita = comidaFavorita;
		this.animalFavorito = animalFavorito;
		this.musicaFavorita = musicaFavorita;
		this.numeroFavorito = numeroFavorito;
		this.github = github;
		this.linkedin = linkedin;
	}

	public Long getIdAluno() {
		return idAluno;
	}

	public void setIdAluno(Long idAluno) {
		this.idAluno = idAluno;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public int getIdade() {
		return idade;
	}

	public void setIdade(int idade) {
		this.idade = idade;
	}

	public String getGenero() {
		return genero;
	}

	public void setGenero(String genero) {
		this.genero = genero;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	public LocalDate getDataNascimento() {
		return dataNascimento;
	}

	public void setDataNascimento(LocalDate dataNascimento) {
		this.dataNascimento = dataNascimento;
	}

	public String getCurso() {
		return curso;
	}

	public void setCurso(String curso) {
		this.curso = curso;
	}

	public String getPeriodo() {
		return periodo;
	}

	public void setPeriodo(String periodo) {
		this.periodo = periodo;
	}

	public boolean getAtivo() {
		return ativo;
	}

	public void setAtivo(boolean ativo) {
		this.ativo = ativo;
	}

	public double getNotaMedia() {
		return notaMedia;
	}

	public void setNotaMedia(double notaMedia) {
		this.notaMedia = notaMedia;
	}

	public String getFilmeFavorito() {
		return filmeFavorito;
	}

	public void setFilmeFavorito(String filmeFavorito) {
		this.filmeFavorito = filmeFavorito;
	}

	public String getSerieFavorita() {
		return serieFavorita;
	}

	public void setSerieFavorita(String serieFavorita) {
		this.serieFavorita = serieFavorita;
	}

	public String getCorFavorita() {
		return corFavorita;
	}

	public void setCorFavorita(String corFavorita) {
		this.corFavorita = corFavorita;
	}

	public String getComidaFavorita() {
		return comidaFavorita;
	}

	public void setComidaFavorita(String comidaFavorita) {
		this.comidaFavorita = comidaFavorita;
	}

	public String getAnimalFavorito() {
		return animalFavorito;
	}

	public void setAnimalFavorito(String animalFavorito) {
		this.animalFavorito = animalFavorito;
	}

	public String getMusicaFavorita() {
		return musicaFavorita;
	}

	public void setMusicaFavorita(String musicaFavorita) {
		this.musicaFavorita = musicaFavorita;
	}

	public String getNumeroFavorito() {
		return numeroFavorito;
	}

	public void setNumeroFavorito(String numeroFavorito) {
		this.numeroFavorito = numeroFavorito;
	}

	public String getGithub() {
		return github;
	}

	public void setGithub(String github) {
		this.github = github;
	}

	public String getLinkedin() {
		return linkedin;
	}

	public void setLinkedin(String linkedin) {
		this.linkedin = linkedin;
	}
	
	
	
	
	
	
}
