package org.example;

import org.example.model.cliente.Cliente;
import org.example.model.cliente.Endereco;
import org.example.model.compra.Compra;
import org.example.model.compra.ItemCompra;
import org.example.model.compra.Produto;
import org.example.model.entrega.EntregaCompra;

import java.util.List;

/**
 * @author Adriano dos Guimarães de Carvalho
 */
public class Principal {
    public static void main(String[] args) {
        final var prod1 = new Produto(1, "Notebook", 3000.0, 10);
        final var prod2 = new Produto(2, "Assinatura Streaming", 2000.0, 20);

        final var cliente1 = new Cliente(1, "João", "joao@email.com", "6399876-5432");
        final var endereco1 = new Endereco("Rua 1", "Palmas", "TO", 1);

        final var itens = List.of(new ItemCompra(prod1, 2), new ItemCompra(prod2, 1));
        final var compra1 = new Compra(1, cliente1, endereco1, itens, Compra.Origem.WEB_SITE);

        /** Usa a Simple Factory definida na própria classe {@link EntregaCompra}
         * para obter um objeto de alguma subclasse que realiza o processamento
         * da entrega de acordo com {@link Compra#origem}*/
        EntregaCompra.newInstance(compra1).processar();
    }
}