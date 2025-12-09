package com.dr4.at.petfriends_almoxarifado.almoxarifado;

import lombok.Data;

import java.util.List;
import java.util.Optional;

@Data
public class PedidoEvento {
    private String tipoEvento;
    private Long idPedido;
    private Long idCliente;
    private Long idAlmoxarifado;
    private List<Movimentacao> movimentacoes;
}

