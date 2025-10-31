package com.senai.apisenaimusic.entities;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

//entity e table com *


@Entity
@Table (name = "tb_album")
public class Album {

 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)  //Gerar valor
 private Long Id;
 
 @NotBlank(message = "O titulo é obrigatório.")
 @Size (min = 3, max = 100, message = "O titulo deve ter entre 3 e 100 caracteres")
 @Column(name = "titulo")
 private String titulo;
 
 @Column(name = "genero_musical")
 private String generoMusical;
 
 @Positive(message = "O Albúm deve ter mais de 0 músicas.")
 @Column(name = "qtd_musicas")
 private int qtdMusicas;
 
 @NotBlank(message ="O ano é obrigatório.")
 @Size(min =2, max = 8, message = "O ano deve ter no minimo 1 digito.")
 @Column(name = "ano_lancamento")
 private int anoLancamento;
 
 public Album() {};
 public Album(String titulo, String generoMusical, int qtdMusicas, int anoLancamento) {
 	this.titulo = titulo;
 	this.generoMusical = generoMusical;
 	this.qtdMusicas = qtdMusicas;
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
 public int getQtdMusicas() {
	return qtdMusicas;
 }
 public void setQtdMusicas(int qtdMusicas) {
	this.qtdMusicas = qtdMusicas;
 }
 public int getAnoLancamento() {
	return anoLancamento;
 }
 public void setAnoLancamento(int anoLancamento) {
	this.anoLancamento = anoLancamento;
 }
}
