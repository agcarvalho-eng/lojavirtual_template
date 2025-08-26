package org.example.model.compra;

/**
 * Define um produto que pode ser vendido pela loja.
 * Os getters são automaticamente fornecidos, têm o mesmo nome de cada atributo e não possuem o prefixo "get".
 * @author Adriano dos Guimarães de Carvalho
 */
public record Produto(long id, String nome, double preco, int estoque) {

}
