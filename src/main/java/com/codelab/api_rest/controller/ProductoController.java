package com.codelab.api_rest.controller;

import com.codelab.api_rest.dto.ProductoDTO;
import com.codelab.api_rest.model.Producto;
import com.codelab.api_rest.service.ProductoService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/productos")
@CrossOrigin(origins = "*")
public class ProductoController {

    private ProductoService service = new ProductoService();

    // LISTAR
    @GetMapping
    public List<Producto> getAll() {
        return service.getAll();
    }

    // BUSCAR POR ID
    @GetMapping("/{id}")
    public Producto getById(@PathVariable Long id) {
        return service.getById(id);
    }

    // CREAR
    @PostMapping
    public Producto create(@Valid @RequestBody ProductoDTO dto) {

        Producto producto = new Producto();

        producto.setNombre(dto.getNombre());
        producto.setCategoria(dto.getCategoria());
        producto.setCantidad(dto.getCantidad());
        producto.setValor(dto.getValor());
        producto.setDescripcion(dto.getDescripcion());

        return service.create(producto);
    }

    // ACTUALIZAR
    @PutMapping("/{id}")
    public Producto update(
            @PathVariable Long id,
            @Valid @RequestBody ProductoDTO dto
    ) {

        Producto producto = new Producto();

        producto.setNombre(dto.getNombre());
        producto.setCategoria(dto.getCategoria());
        producto.setCantidad(dto.getCantidad());
        producto.setValor(dto.getValor());
        producto.setDescripcion(dto.getDescripcion());

        return service.update(id, producto);
    }

    // ELIMINAR
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}