package com.example.demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityReturnValueHandler;

import com.example.demo.model.Usuario;
import com.example.demo.services.UsuarioService;

@RestController
@RequestMapping(value = "/usuario")

public class UsuarioControler {
	@Autowired
	private UsuarioService service;
	//GET -> localhost:8081/usuario -> listar todos os usuários
	@GetMapping
	//public List<Usuario> listarUsuarios(){
		//return service.listarUsuarios();
	public ResponseEntity<List<Usuario>> procurarTodos(){
		List<Usuario> listaDeUsuarios = service.listarUsuarios();
		return ResponseEntity.status(HttpStatus.OK).body(listaDeUsuarios);
	}
	//GET -> localhost:8081/usuario/2 -> buscando pelo Usuario com id 2
	@GetMapping(value ="/{id}")
	public Usuario buscarUsuarioPorId(@PathVariable Long id) {
		return service.buscarUsuarioPorId(id);
	}
	//POST -> localhost:8081/usuario -> cadastrar novo usuário
	@PostMapping
	public String criarUsuario(@RequestBody Usuario usuario) {
		String response = service.criarUsuario(usuario);
		return response;
	}
	
	//PUT -> localhost:8081/usuario/3 -> busca o usuário para editar e envia atualizado
	@PutMapping(value = "/{id}")
	public String editarUsuario(@PathVariable Long id, @RequestBody Usuario usuario) {
		String response = service.editarUsuario(id, usuario);
		return response;
	}
	
	//DELETE ->  localhost:8081/usuario/3 -> busca o usuário para excluir e exclui ele
	@DeleteMapping(value = "/{id}")
	public String excluirUsuario(@PathVariable Long id) {
		String response = service.excluirUsuario(id);
		return response;
	}
	
}
