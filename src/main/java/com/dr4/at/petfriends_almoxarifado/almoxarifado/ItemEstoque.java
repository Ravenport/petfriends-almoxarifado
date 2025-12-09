package com.dr4.at.petfriends_almoxarifado.almoxarifado;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Data;

@Embeddable
@Data
public class ItemEstoque {
    @Column
    private String nomeItem;
    @Column
    private Integer quantidade;
    @Column
    private Double preco;
}
