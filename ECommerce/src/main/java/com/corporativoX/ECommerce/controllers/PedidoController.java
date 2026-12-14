package com.corporativoX.ECommerce.controllers;

import com.corporativoX.ECommerce.dtos.PedidoRequestDTO;
import com.corporativoX.ECommerce.dtos.PedidoResponseDTO;
import com.corporativoX.ECommerce.services.PedidoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @GetMapping
    public ResponseEntity<List<PedidoResponseDTO>> getPedido(){
        List<PedidoResponseDTO> pedidos = pedidoService.obtenerTodos();
        return ResponseEntity.ok(pedidos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PedidoResponseDTO> getPorId(@PathVariable Integer id){
        PedidoResponseDTO pedido = pedidoService.obtenerPorId(id);
        return ResponseEntity.ok(pedido);
    }

    @PostMapping
    public ResponseEntity<PedidoResponseDTO> guardar(@Valid @RequestBody PedidoRequestDTO dto){
        PedidoResponseDTO pedido = pedidoService.guardar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(pedido);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id){
        pedidoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
