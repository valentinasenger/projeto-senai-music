package com.senai.apisenaimusic.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

//entity e table com *

@Entity
@Table(name = "tb_artista")
public class Artista {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) // Gerar valor
	private Long Id;

	@NotBlank(message = "O nome é obrigatório.")
	@Size(min = 3, max = 100, message = "O nome do artista deve ter entre 3 e 100 caracteres")
	@Column(name = "nome_artista")
	private String nome;

	@NotBlank(message = "O gênero musical é obrigatório.")
	@Size(min = 1, max = 100)
	@Column(name = "genero_musical")
	private String generoMusical;

	@Column(name = "nacionalidade")
	private String nacionalidade;

	@Min(value = 1910)
	@Column(name = "ano_estreia")
	private int anoEstreia;

	public Artista() {
	};

	public Artista(String nome, String generoMusical, String nacionalidade, int anoEstreia) {
		this.nome = nome;
		this.generoMusical = generoMusical;
		this.nacionalidade = nacionalidade;
		this.anoEstreia = anoEstreia;
	}

	public Long getId() {
		return Id;
	}

	public void setId(Long id) {
		Id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getGeneroMusical() {
		return generoMusical;
	}

	public void setGeneroMusical(String generoMusical) {
		this.generoMusical = generoMusical;
	}

	public String getNacionalidade() {
		return nacionalidade;
	}

	public void setNacionalidade(String nacionalidade) {
		this.nacionalidade = nacionalidade;
	}

	public int getAnoEstreia() {
		return anoEstreia;
	}

	public void setAnoEstreia(int anoEstreia) {
		this.anoEstreia = anoEstreia;
	}
}
