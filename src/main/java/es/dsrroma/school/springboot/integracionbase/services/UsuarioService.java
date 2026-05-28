package es.dsrroma.school.springboot.integracionbase.services;

import java.util.List;

import es.dsrroma.school.springboot.integracionbase.models.Usuario;

public interface UsuarioService {
	Usuario crear(Usuario nuevoUsuario);
	void eliminar(Long id);
	Usuario buscarPorId(Long id);
	List<Usuario> listarTodos();

}
