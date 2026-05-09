package com.codelab.api_rest.service;

import com.codelab.api_rest.model.Usuario;
import com.codelab.api_rest.repository.UsuarioRepository;

import java.util.List;

public class UsuarioService {

    private UsuarioRepository repository = new UsuarioRepository();

    // LISTAR
    public List<Usuario> getAll() {
        return repository.findAll();
    }

    // BUSCAR POR ID
    public Usuario getById(Long id) {

        Usuario usuario = repository.findById(id);

        if (usuario == null) {
            throw new RuntimeException("Usuario no encontrado");
        }

        return usuario;
    }

    // CREAR
    public Usuario create(Usuario usuario) {
        return repository.save(usuario);
    }

    // ACTUALIZAR
    public Usuario update(Long id, Usuario usuario) {

        Usuario actualizado = repository.update(id, usuario);

        if (actualizado == null) {
            throw new RuntimeException("Usuario no encontrado");
        }

        return actualizado;
    }

    // ELIMINAR
    public void delete(Long id) {

        Usuario usuario = repository.findById(id);

        if (usuario == null) {
            throw new RuntimeException("Usuario no encontrado");
        }

        repository.delete(id);
    }
}