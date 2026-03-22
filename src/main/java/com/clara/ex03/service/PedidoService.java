package com.clara.ex03.service;

import com.clara.ex03.models.PedidoModel;
import com.clara.ex03.repositorie.PedidoRepositorie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepositorie pedidoRepositorie;

    public List<PedidoModel> findAll(){
        return pedidoRepositorie.findAll();
    }

    public PedidoModel criarPedido(PedidoModel pedido){
        return pedidoRepositorie.save(pedido);
    }

    public Optional<PedidoModel> findById(Long id){
        return pedidoRepositorie.findById(id);
    }

    public PedidoModel atualizarStatus(Long id, PedidoModel pedidoModel){
    PedidoModel model = pedidoRepositorie.findById(id).get();
    model.setStatus(pedidoModel.getStatus());
    return pedidoRepositorie.save(model);
    }

    public void remover(Long id){
        pedidoRepositorie.deleteById(id);
    }
}
