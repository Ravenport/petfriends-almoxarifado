package com.dr4.at.petfriends_almoxarifado.almoxarifado;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class Almoxarifado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private Long idPedido;

    @Column
    private Long idCliente;

    @OneToMany(mappedBy = "almoxarifado", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Movimentacao> movimentacoes;
}
