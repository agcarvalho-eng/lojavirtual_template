package org.example.model.compra;

import org.example.model.cliente.Cliente;
import org.example.model.cliente.Endereco;

import java.util.List;

/**
 * Pedido de compra realizado por um {@link Cliente}
 * a ser entregue em um determinado {@link Endereco}.
 * Os getters são automaticamente fornecidos, têm o mesmo nome de cada atributo e não possuem o prefixo "get".
 * @param origem indica por onde o cliente realizou a compra
 * @author Adriano dos Guimarães de Carvalho
 */
public record Compra(long id, Cliente cliente, Endereco endereco, List<ItemCompra> itens, Origem origem) {

    /**
     * Define a origem de uma compra, que indicará alguns passos do processo de entrega.
     * Por exemplo. Se a compra foi realizada no website da loja,
     * a entrega é realizada por Transportadora terceirizada.
     * Se foi na loja física, a entrega é realizada pelo setor de transporte da própria loja.
     */
    public enum Origem {
        /**
         * Indica que uma compra foi realizada no site da empresa.
         */
        WEB_SITE,

        /**
         * Indica que uma compra foi realizada em uma loja física da empresa.
         */
        LOJA_FISICA
    }
}
