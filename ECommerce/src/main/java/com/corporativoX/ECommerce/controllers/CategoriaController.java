package com.corporativoX.ECommerce.controllers;

import com.corporativoX.ECommerce.dtos.CategoriaRequestDTO;
import com.corporativoX.ECommerce.dtos.CategoriaResponseDTO;
import com.corporativoX.ECommerce.services.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categorias")
public class CategoriaController {
    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @GetMapping
    public ResponseEntity<List<CategoriaResponseDTO>> getCategoria(){
        List<CategoriaResponseDTO> categoria = categoriaService.obtenerTodas();
        return ResponseEntity.ok(categoria);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoriaResponseDTO>getPorId(@PathVariable Integer id){
        CategoriaResponseDTO categoria = categoriaService.obtenerPorId(id);
        return ResponseEntity.ok(categoria);
    }

    @PostMapping
    public ResponseEntity<CategoriaResponseDTO> guardar(@Valid @RequestBody CategoriaRequestDTO dto){
        CategoriaResponseDTO categoria = categoriaService.guardar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(categoria);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id){
        categoriaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }


}
