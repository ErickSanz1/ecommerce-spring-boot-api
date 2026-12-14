package com.corporativoX.ECommerce.services.impl;

import com.corporativoX.ECommerce.domain.Categoria;
import com.corporativoX.ECommerce.domain.Producto;
import com.corporativoX.ECommerce.dtos.ProductoRequestDTO;
import com.corporativoX.ECommerce.dtos.ProductoResponseDTO;
import com.corporativoX.ECommerce.exceptions.ResourceNotFoundException;
import com.corporativoX.ECommerce.mappers.ProductoMapper;
import com.corporativoX.ECommerce.repositories.CategoriaRepository;
import com.corporativoX.ECommerce.repositories.ProductoRepository;
import com.corporativoX.ECommerce.services.ProductoService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;

    public ProductoServiceImpl(ProductoRepository productoRepository, CategoriaRepository categoriaRepository) {
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
    }

    @Override
    public List<ProductoResponseDTO> obtenerTodos() {
        return productoRepository.findAll()
                .stream()
                .map(ProductoMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ProductoResponseDTO obtenerPorId(Integer id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con id: " + id));
        return ProductoMapper.toResponseDTO(producto);
    }

    @Override
    public ProductoResponseDTO guardar(ProductoRequestDTO dto) {
        Categoria categoria = categoriaRepository.findById(dto.getCategoriaId())
                .orElseThrow(() -> new ResourceNotFoundException("Categoria no encontrada con id: "+
                        dto.getCategoriaId()));
        Producto producto = ProductoMapper.toEntity(dto);
        producto.setCategoria(categoria);
        Producto productoGuardado = productoRepository.save(producto);
        return ProductoMapper.toResponseDTO(productoGuardado);
    }

    @Override
    public void eliminar(Integer id) {
        if(!productoRepository.existsById(id)){
            throw new ResourceNotFoundException("Producto no encontrado con id: " + id);
        }
        productoRepository.deleteById(id);
    }
}
