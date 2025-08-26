package org.example.model.cliente;

/**
 * Endereço de um cliente.
 * Os getters são automaticamente fornecidos, têm o mesmo nome de cada atributo e não possuem o prefixo "get".
 * @author Adriano dos Guimarães de Carvalho
 */
public record Endereco(String logradouro, String cidade, String uf, int numero) {
}
