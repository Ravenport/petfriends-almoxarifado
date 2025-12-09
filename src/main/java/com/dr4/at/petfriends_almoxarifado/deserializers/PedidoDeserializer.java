package com.dr4.at.petfriends_almoxarifado.deserializers;

import com.dr4.at.petfriends_almoxarifado.almoxarifado.PedidoEvento;
import org.apache.kafka.common.errors.SerializationException;
import org.apache.kafka.common.serialization.Deserializer;
import tools.jackson.databind.ObjectMapper;

import java.util.Map;

public class PedidoDeserializer implements Deserializer<PedidoEvento> {
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void configure(Map<String, ?> configs, boolean isKey) {
        Deserializer.super.configure(configs, isKey);
    }

    @Override
    public PedidoEvento deserialize(String s, byte[] bytes) {
        if(bytes == null || bytes.length == 0){
            throw new SerializationException("Nenhum pedido encontrado, para ser deserializado.");
        }

        try {
            return objectMapper.readValue(bytes, PedidoEvento.class);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}