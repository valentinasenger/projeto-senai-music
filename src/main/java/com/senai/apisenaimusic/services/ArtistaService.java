package com.senai.apisenaimusic.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.senai.apisenaimusic.entities.Artista;
import com.senai.apisenaimusic.repositories.ArtistaRepository;

@Service
public class ArtistaService {

	@Autowired
	private ArtistaRepository repository;
	
	public Artista salvar(Artista artista) {
		return repository.save(artista);
	}
	public List<Artista> listarArtista(){
		return repository.findAll();
	}
	public Artista buscarPorId(Long id) {
		return repository.findById(id).orElse(null);
	}
	public void deletar(Long id) {
		repository.deleteById(id);
	}
}
