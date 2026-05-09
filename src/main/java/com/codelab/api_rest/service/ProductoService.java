package com.codelab.api_rest.service;

import com.codelab.api_rest.model.Producto;
import com.codelab.api_rest.repository.ProductoRepository;

import java.util.List;

public class ProductoService {

    private ProductoRepository repository = new ProductoRepository();

    // LISTAR
    public List<Producto> getAll() {
        return repository.findAll();
    }

    // BUSCAR POR ID
    public Producto getById(Long id) {

        Producto producto = repository.findById(id);

        if (producto == null) {
            throw new RuntimeException("Producto no encontrado");
        }

        return producto;
    }

    // CREAR
    public Producto create(Producto producto) {
        return repository.save(producto);
    }

    // ACTUALIZAR
    public Producto update(Long id, Producto producto) {

        Producto actualizado = repository.update(id, producto);

        if (actualizado == null) {
            throw new RuntimeException("Producto no encontrado");
        }

        return actualizado;
    }

    // ELIMINAR
    public void delete(Long id) {

        Producto producto = repository.findById(id);

        if (producto == null) {
            throw new RuntimeException("Producto no encontrado");
        }

        repository.delete(id);
    }
}
