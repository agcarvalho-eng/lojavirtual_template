package org.example.model.entrega;

import org.example.model.compra.Compra;

/**
 * @author Adriano dos Guimarães de Carvalho
 */
public class EntregaCompraLojaFisica extends EntregaCompra{

    public EntregaCompraLojaFisica(Compra compra) {
        super(compra);
    }

    @Override
    void solicitarEntregaProduto() {
        System.out.println("1 - Compra realizada através de nossa loja física.\n" +
                "Sua entrega será realizada por meio da transportora contratada por nossa empresa.\n");
    }

    @Override
    void enviarNotificacaoCliente() {
        System.out.println("2 - Mensagem via Whatsapp:\n" +
                "Compra confirmada. Estamos separando seu produto para a realização da entrega.\n");
    }
}
