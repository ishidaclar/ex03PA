package com.clara.ex03.controller;


import com.clara.ex03.models.PedidoModel;
import com.clara.ex03.service.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(path="/pedidos")

public class PedidoController {

@Autowired
    private PedidoService pedidoService;

@GetMapping
    public ResponseEntity<List<PedidoModel>> findAll(){
    List<PedidoModel> requeste = pedidoService.findAll();
    return ResponseEntity.ok().body(requeste);
}

@PostMapping ResponseEntity<PedidoModel> criarPedido(@RequestBody PedidoModel pedido){
    PedidoModel requeste = pedidoService.criarPedido(pedido);
    URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(pedido.getId()).toUri();

    return ResponseEntity.created(uri).body(requeste);
}

@DeleteMapping("/{id}")
    public ResponseEntity<PedidoModel> deletar (@PathVariable Long id){
    pedidoService.remover(id);
    return ResponseEntity.noContent().build();
}

@GetMapping("/{id}")
    public Optional<PedidoModel> buscarId (@PathVariable Long id){
    return pedidoService.findById(id);
}
}
