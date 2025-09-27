package com.luck.spring_app.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.luck.spring_app.model.Usuario;
import com.luck.spring_app.repository.UsuarioRepository;

@Service
public class UsuarioService {
	@Autowired
	private UsuarioRepository usuarioRepository;
	
	public void addUsuario(Usuario usuario) {
		Usuario user = new Usuario(usuario.getNome(), usuario.getIdade());
		usuarioRepository.save(user);
	}
	
	public Usuario getUsuario(Integer id) {
		Usuario user = usuarioRepository.findById(id).orElseThrow(() -> new RuntimeException());
		
		return user;
	}
	
	public void dellUsuario(Integer id) {
		usuarioRepository.deleteById(id);
	}
	
	public void putUsuario(Integer id, Usuario usuario) {
		Usuario user = usuarioRepository.findById(id).orElseThrow(() -> new RuntimeException());
		
		user.setNome(usuario.getNome());
		user.setIdade(usuario.getIdade());
		
		usuarioRepository.save(user);
	}
}