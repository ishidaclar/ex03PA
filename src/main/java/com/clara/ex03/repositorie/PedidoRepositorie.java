package com.clara.ex03.repositorie;

import com.clara.ex03.models.PedidoModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepositorie extends JpaRepository<PedidoModel,Long> {
}
