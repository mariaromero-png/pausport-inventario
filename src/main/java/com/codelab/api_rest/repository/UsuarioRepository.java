package com.codelab.api_rest.repository;

import com.codelab.api_rest.model.Usuario;
import java.util.*;

public class UsuarioRepository {

    private Map<Long, Usuario> data = new HashMap<>();
    private Long idCounter = 1L;

    // LISTAR
    public List<Usuario> findAll() {
        return new ArrayList<>(data.values());
    }

    // BUSCAR POR ID
    public Usuario findById(Long id) {
        return data.get(id);
    }

    // CREAR
    public Usuario save(Usuario usuario) {

        usuario.setId(idCounter++);

        data.put(usuario.getId(), usuario);

        return usuario;
    }

    // ACTUALIZAR
    public Usuario update(Long id, Usuario usuario) {

        Usuario existente = data.get(id);

        if (existente != null) {

            existente.setNombre(usuario.getNombre());
            existente.setEmail(usuario.getEmail());
            existente.setRol(usuario.getRol());

            data.put(id, existente);

            return existente;
        }

        return null;
    }

    // ELIMINAR
    public void delete(Long id) {
        data.remove(id);
    }
}