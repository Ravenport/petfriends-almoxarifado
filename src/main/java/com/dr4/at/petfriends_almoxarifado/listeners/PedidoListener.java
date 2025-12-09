package com.dr4.at.petfriends_almoxarifado.listeners;

import com.dr4.at.petfriends_almoxarifado.almoxarifado.AlmoxarifadoService;
import com.dr4.at.petfriends_almoxarifado.almoxarifado.PedidoEvento;
import org.springframework.kafka.annotation.KafkaListener;

public class PedidoListener {
    private AlmoxarifadoService almoxarifadoService;

    public PedidoListener(AlmoxarifadoService almoxarifadoService) {
        this.almoxarifadoService = almoxarifadoService;
    }

    @KafkaListener(topics = "petfriendsPedidos", groupId = "almoxarifado")
    void listener(PedidoEvento evento){
        switch (evento.getTipoEvento()) {
            case "CRIADO":
                almoxarifadoService.createAlmoxarifado(evento);
            break;
            case "CANCELADO":
                almoxarifadoService.deleteAlmoxarifado(evento.getIdAlmoxarifado());
            break;
            case "UPDATE":
                almoxarifadoService.updateAlmoxarifado(evento);
            break;
            default:
            break;
        }
    }
}