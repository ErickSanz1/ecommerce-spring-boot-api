package com.corporativoX.ECommerce.services.impl;

import com.corporativoX.ECommerce.domain.Cliente;
import com.corporativoX.ECommerce.dtos.ClienteRequestDTO;
import com.corporativoX.ECommerce.dtos.ClienteResponseDTO;
import com.corporativoX.ECommerce.exceptions.ResourceNotFoundException;
import com.corporativoX.ECommerce.mappers.ClienteMapper;
import com.corporativoX.ECommerce.repositories.ClienteRepository;
import com.corporativoX.ECommerce.services.ClienteService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteServiceImpl(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Override
    public List<ClienteResponseDTO> obtenerTodos() {
        return clienteRepository.findAll()
                .stream()
                .map(ClienteMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ClienteResponseDTO obtenerPorId(Integer id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado con id: "+ id));
        return ClienteMapper.toResponseDTO(cliente);
    }

    @Override
    public ClienteResponseDTO guardar(ClienteRequestDTO dto) {
        Cliente cliente = ClienteMapper.toEntity(dto);
        Cliente clienteGuardado = clienteRepository.save(cliente);
        return ClienteMapper.toResponseDTO(clienteGuardado);
    }

    @Override
    public void eliminar(Integer id) {
        if(!clienteRepository.existsById(id)){
            throw new ResourceNotFoundException("Cliente no encontrado con id: "+ id);
        }
        clienteRepository.deleteById(id);
    }
}
