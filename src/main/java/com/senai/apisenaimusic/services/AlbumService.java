package com.senai.apisenaimusic.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.senai.apisenaimusic.entities.Album;
import com.senai.apisenaimusic.repositories.AlbumRepository;

@Service
public class AlbumService {

	@Autowired
	private AlbumRepository repository;
	
	public Album salvar(Album album) {
		return repository.save(album);
	}
	public List<Album> listarAlbum(){
		return repository.findAll();
	}
	public Album buscarPorId(Long id) {
		return repository.findById(id).orElse(null);
	}
	public void deletar(Long id) {
		repository.deleteById(id);
	}
}
