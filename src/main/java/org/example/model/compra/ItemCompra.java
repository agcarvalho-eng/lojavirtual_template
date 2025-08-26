package org.example.model.compra;

/**
 * Item de um pedido de {@link Compra}.
 * Os getters são automaticamente fornecidos, têm o mesmo nome de cada atributo e não possuem o prefixo "get".
 * @param produto produto comprado
 * @param quant quantidade escolhida pelo cliente
 * @author Adriano dos Guimarães de Carvalho
 */
public record ItemCompra(Produto produto, int quant) {
}