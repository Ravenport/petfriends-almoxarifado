package com.dr4.at.petfriends_almoxarifado.almoxarifado;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlmoxarifadoService {
    private AlmoxarifadoRepository almoxarifadoRepository;

    public AlmoxarifadoService(AlmoxarifadoRepository almoxarifadoRepository) {
        this.almoxarifadoRepository = almoxarifadoRepository;
    }

    public void createAlmoxarifado(PedidoEvento pedidoEvento) {
        try {
            almoxarifadoRepository.save(mountAlmoxarifado(pedidoEvento));
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public void deleteAlmoxarifado(Long idAlmoxarifado) {
        try {
            almoxarifadoRepository.deleteById(idAlmoxarifado);
        } catch (Exception e) {
            throw new IllegalArgumentException(e.getMessage());
        }
    }

    public void updateAlmoxarifado(PedidoEvento pedidoEvento) {
        try {
            Almoxarifado almoxarifado = almoxarifadoRepository.findById(pedidoEvento.getIdAlmoxarifado()).get();

            almoxarifado.setMovimentacoes(mountMovimentacoes(almoxarifado, pedidoEvento));

            almoxarifadoRepository.save(almoxarifado);
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    private Almoxarifado mountAlmoxarifado(PedidoEvento pedidoEvento) {
        Almoxarifado almoxarifado = new Almoxarifado();
        almoxarifado.setIdCliente(pedidoEvento.getIdCliente());
        almoxarifado.setIdPedido(pedidoEvento.getIdPedido());
        almoxarifado.setMovimentacoes(mountMovimentacoes(almoxarifado, pedidoEvento));

        return almoxarifado;
    }

    private List<Movimentacao> mountMovimentacoes(Almoxarifado almoxarifado, PedidoEvento pedidoEvento) {
        if(pedidoEvento.getMovimentacoes() != null) {
            for(Movimentacao movimentacao : pedidoEvento.getMovimentacoes()) {
                movimentacao.setAlmoxarifado(almoxarifado);

                if(movimentacao.getEstoques() != null) {
                    for(Estoque estoque : movimentacao.getEstoques()) {
                        estoque.getMovimentacoes().add(movimentacao);
                    }
                }
            }
        }

        return pedidoEvento.getMovimentacoes();
    }
}
