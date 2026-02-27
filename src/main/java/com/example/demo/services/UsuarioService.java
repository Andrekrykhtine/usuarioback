package com.example.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.exceptions.NaoEncontradoException;
import com.example.demo.handler.ExceptionHandlers;
import com.example.demo.model.Usuario;
import com.example.demo.repositories.UsuarioRepository;


@Service
public class UsuarioService {

    private final ExceptionHandlers exceptionHandlers;

	@Autowired
	private UsuarioRepository repository;

    UsuarioService(ExceptionHandlers exceptionHandlers) {
        this.exceptionHandlers = exceptionHandlers;
    }
	
	//GET - lista todos os usuários na tabela Usuario
	public List<Usuario> listarUsuarios(){
//		List<Usuario> lista = repository.findAll();
//		return lista;
		return repository.findAll();
	}
	
	//GET by id - busca um usuário pelo seu Id
	public Usuario buscarUsuarioPorId(Long id) {
		return repository.findById(id)
			.orElseThrow(()-> new NaoEncontradoException("ID invalido! Usuario não encontrado!"));
	}
	
	//POST - cria um novo usuário na tabela Usuario
	public String criarUsuario(Usuario usuario) {
		repository.save(usuario);
		return "Usuário cadastrado com sucesso!";
	}
	
	//PUT - edita um usuário existente
	public String editarUsuario(Long id, Usuario usuario) {
	    Usuario response = buscarUsuarioPorId(id);
	    
	    // Atualiza apenas campos não-nulos
	    if (usuario.getNome() != null) {
	        response.setNome(usuario.getNome());
	    }
	    if (usuario.getSenha() != null) {
	        response.setSenha(usuario.getSenha());
	    }
	    if (usuario.getEmail() != null) {
	        response.setEmail(usuario.getEmail());
	    }
	    
	    repository.save(response);
	    return "Usuário editado com sucesso";
	}
	
	//DELETE - excluir um usuário existente
	public String excluirUsuario(Long id) {
		Usuario response = buscarUsuarioPorId(id);
		repository.delete(response);
		return "Usuário excluído com sucesso!";
	}
}
