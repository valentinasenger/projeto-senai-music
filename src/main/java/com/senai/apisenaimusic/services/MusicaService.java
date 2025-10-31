package com.senai.apisenaimusic.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.senai.apisenaimusic.entities.Musica;
import com.senai.apisenaimusic.repositories.MusicaRepository;


@Service
public class MusicaService {

	@Autowired
	private MusicaRepository repository;
	
	public Musica salvar(Musica musica) {
		return repository.save(musica);
	}
	public List<Musica> listarMusica(){
		return repository.findAll();
	}
	public Musica buscarPorId(Long id) {
		return repository.findById(id).orElse(null);
	}
	public void deletar(Long id) {
		repository.deleteById(id);
	}
}