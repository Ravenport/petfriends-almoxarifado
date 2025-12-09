package com.dr4.at.petfriends_almoxarifado.almoxarifado;

import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class Movimentacao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToMany(mappedBy = "movimentacoes")
    private List<Estoque> estoques = new ArrayList<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="almoxarifado_id", nullable = false)
    private Almoxarifado almoxarifado;
}
