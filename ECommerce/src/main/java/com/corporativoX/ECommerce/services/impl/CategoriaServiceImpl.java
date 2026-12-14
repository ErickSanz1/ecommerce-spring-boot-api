package com.corporativoX.ECommerce.services.impl;

import com.corporativoX.ECommerce.domain.Categoria;
import com.corporativoX.ECommerce.dtos.CategoriaRequestDTO;
import com.corporativoX.ECommerce.dtos.CategoriaResponseDTO;
import com.corporativoX.ECommerce.exceptions.ResourceNotFoundException;
import com.corporativoX.ECommerce.mappers.CategoriaMapper;
import com.corporativoX.ECommerce.repositories.CategoriaRepository;
import com.corporativoX.ECommerce.services.CategoriaService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoriaServiceImpl implements CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaServiceImpl(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    @Override
    public List<CategoriaResponseDTO> obtenerTodas() {
        return categoriaRepository.findAll()
                .stream()
                .map(CategoriaMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public CategoriaResponseDTO obtenerPorId(Integer id) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoria no encontrada con id: " + id));
        return CategoriaMapper.toResponseDTO(categoria);
    }

    @Override
    public CategoriaResponseDTO guardar(CategoriaRequestDTO dto) {
        Categoria categoria = CategoriaMapper.toEntity(dto);

        Categoria categoriaGuardado = categoriaRepository.save(categoria);
        return CategoriaMapper.toResponseDTO(categoriaGuardado);
    }

    @Override
    public void eliminar(Integer id) {
        if(!categoriaRepository.existsById(id)){
            throw new ResourceNotFoundException("Categoria no encontrado con id: " + id);
        }

        categoriaRepository.deleteById(id);
    }
}
