package com.codelab.api_rest.repository;

import com.codelab.api_rest.model.Producto;

import java.util.*;

public class ProductoRepository {

    private Map<Long, Producto> data = new HashMap<>();
    private Long idCounter = 1L;

    // LISTAR
    public List<Producto> findAll() {
        return new ArrayList<>(data.values());
    }

    // BUSCAR POR ID
    public Producto findById(Long id) {
        return data.get(id);
    }

    // CREAR
    public Producto save(Producto producto) {
        producto.setId(idCounter++);
        data.put(producto.getId(), producto);
        return producto;
    }

    // ACTUALIZAR
    public Producto update(Long id, Producto producto) {

        Producto existente = data.get(id);

        if (existente != null) {
            producto.setId(id);
            data.put(id, producto);
            return producto;
        }

        return null;
    }

    // ELIMINAR
    public void delete(Long id) {
        data.remove(id);
    }
}