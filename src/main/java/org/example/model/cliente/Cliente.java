package org.example.model.cliente;

/**
 * Cliente da loja virtual.
 * O cliente em geral tem uma lista de endereços cadastrados, que não foi representada aqui por simplificação.
 * Os getters são automaticamente fornecidos, têm o mesmo nome de cada atributo e não possuem o prefixo "get".
 * @author Adriano dos Guimarães de Carvalho
 */
public record Cliente(long id, String nome, String email, String whatsapp) {
}