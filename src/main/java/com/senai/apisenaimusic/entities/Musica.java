package com.senai.apisenaimusic.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

//entity e table com *


@Entity
@Table (name = "tb_musica")
public class Musica {

 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)  //Gerar valor
 private Long Id;
 
 @NotBlank(message = "O titulo é obrigatório.")
 @Size (min = 1, max = 100, message = "O nome do artista deve ter entre 1 e 100 caracteres")
 @Column(name = "titulo")
 private String titulo;
 
 @NotBlank(message = "O gênero musical é obrigatório.")
 @Size(min = 1, max = 100, message = "O gênero deve ter entre 1 e 100 caracteres.")
 @Column(name = "genero_musical")
 private String generoMusical;
 
 @Positive(message = "A duração deve ser maior que 0")
 @Column(name = "duracao")
 private double duracao;
 
 @Min(value=1910)
 @Column(name = "ano_lancamento")
 private int anoLancamento;
 
 public Musica() {};
 public Musica(String titulo, String generoMusical, double duracao, int anoLancamento) {
 	this.titulo = titulo;
 	this.generoMusical = generoMusical;
 	this.duracao = duracao;
 	this.anoLancamento = anoLancamento;
 }
 public Long getId() {
	return Id;
 }
 public void setId(Long id) {
	Id = id;
 }
 public String getTitulo() {
	return titulo;
 }
 public void setTitulo(String titulo) {
	this.titulo = titulo;
 }
 public String getGeneroMusical() {
	return generoMusical;
 }
 public void setGeneroMusical(String generoMusical) {
	this.generoMusical = generoMusical;
 }
 public double getDuracao() {
	return duracao;
 }
 public void setDuracao(double duracao) {
	this.duracao = duracao;
 }
 public int getAnoLancamento() {
	return anoLancamento;
 }
 public void setAnoLancamento(int anoLancamento) {
	this.anoLancamento = anoLancamento;
 }
}