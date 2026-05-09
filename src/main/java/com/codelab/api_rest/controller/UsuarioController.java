package com.codelab.api_rest.controller;

import com.codelab.api_rest.dto.UsuarioDTO;
import com.codelab.api_rest.model.Usuario;
import com.codelab.api_rest.service.UsuarioService;

import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {

    private UsuarioService service = new UsuarioService();

    // LISTAR TODOS
    @GetMapping
    public List<Usuario> getAll() {
        return service.getAll();
    }

    // OBTENER POR ID
    @GetMapping("/{id}")
    public Usuario getById(@PathVariable Long id) {
        return service.getById(id);
    }

    // CREAR
    @PostMapping
    public Usuario create(@Valid @RequestBody UsuarioDTO dto) {

        Usuario usuario = new Usuario();

        usuario.setNombre(dto.getNombre());
        usuario.setEmail(dto.getEmail());
        usuario.setRol(dto.getRol());

        return service.create(usuario);
    }

    // ACTUALIZAR
    @PutMapping("/{id}")
    public Usuario update(@PathVariable Long id,
                          @Valid @RequestBody UsuarioDTO dto) {

        Usuario usuario = new Usuario();

        usuario.setNombre(dto.getNombre());
        usuario.setEmail(dto.getEmail());
        usuario.setRol(dto.getRol());

        return service.update(id, usuario);
    }

    // ELIMINAR
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    // PRUEBA
    @GetMapping("/health")
    public String health() {
        return "OK";
    }
}