package com.corporativoX.ECommerce.services.impl;

import com.corporativoX.ECommerce.domain.Cliente;
import com.corporativoX.ECommerce.domain.Pedido;
import com.corporativoX.ECommerce.dtos.PedidoRequestDTO;
import com.corporativoX.ECommerce.dtos.PedidoResponseDTO;
import com.corporativoX.ECommerce.exceptions.ResourceNotFoundException;
import com.corporativoX.ECommerce.mappers.PedidoMapper;
import com.corporativoX.ECommerce.repositories.ClienteRepository;
import com.corporativoX.ECommerce.repositories.PedidoRepository;
import com.corporativoX.ECommerce.services.PedidoService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PedidoServiceImpl implements PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;

    public PedidoServiceImpl(PedidoRepository pedidoRepository, ClienteRepository clienteRepository) {
        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
    }

    @Override
    public List<PedidoResponseDTO> obtenerTodos() {
        return pedidoRepository.findAll()
                .stream()
                .map(PedidoMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public PedidoResponseDTO obtenerPorId(Integer id) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido no encontrado con id: "+ id));
        return PedidoMapper.toResponseDTO(pedido);
    }

    @Override
    public PedidoResponseDTO guardar(PedidoRequestDTO dto) {
        Cliente cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado con id: "+
                        dto.getClienteId()));
        Pedido pedido = PedidoMapper.toEntity(dto);
        pedido.setCliente(cliente);
        Pedido pedidoGuardado = pedidoRepository.save(pedido);
        return PedidoMapper.toResponseDTO(pedidoGuardado);
    }

    @Override
    public void eliminar(Integer id) {
        if(!pedidoRepository.existsById(id)){
            throw new ResourceNotFoundException("Pedido no encontrado con id: "+ id);
        }
        pedidoRepository.deleteById(id);
    }
}
