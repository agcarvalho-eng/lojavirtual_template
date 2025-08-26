package org.example.model.entrega;


import org.example.model.cliente.Cliente;
import org.example.model.compra.Compra;

/**
 * Define os processos para realização de uma entrega de uma {@link Compra}
 * de um determinado {@link Cliente}.
 * Etapas do processo de entrega variam conforme a {@link Compra#origem()}.
 * @author Adriano dos Guimarães de Carvalho
 */
public abstract class EntregaCompra {
    private final Compra compra;

    /** Construtor privado para impedir a instanciação da classe
     * diretamente. Assim, obriga o uso da simple factory implementada
     * aqui, por meio do método {@link #newInstance(Compra)}.
     * Esta restrição deve ser mantida ao fazer alterações no projeto.  */
    protected EntregaCompra(final Compra compra){
        this.compra = compra;
    }

    public Compra getCompra() {
        return compra;
    }

    /**
     * Processa a entrega de um pedido de compra.
     * ETAPAS:
     * ! Considerar pagamento já confirmado
     * 1. Enviar e-mail ao setor de transporte solicitando entrega dos produtos
     * 1.1 SE compra pelo website == Transporte da Empresa
     * 1.2 SE compra pela loja física == Transportadora Terceirizada
     * 2. Enviar notificação ao cliente indicando "entrega solicita"
     * 2.1 SE compra pelo website == notificação por e-mail
     * 2.2 SE compra pela loja física == notificação por whatsapp
     * 3. Monitorar entrega do produto
     *      Mesma implementação tanto para loja fisica ou website
     *      Somente um print "Monitorando tempo de entrega do pedido 1 para o cliente João"
     * !!! Todas as etapas devem ser implementadas em métodos que simplesmente executam prints
     */
    public final void processar(){
        System.out.printf("--- Iniciando processo de entrega para a compra %d (origem: %s) ---\n",
                getCompra().id(), getCompra().origem());
        solicitarEntregaProduto();
        enviarNotificacaoCliente();
        monitorarEntregaProduto();
        System.out.println("--- PROCESSO DE ENTREGA FINALIZADO ---\n");
    }

    abstract void solicitarEntregaProduto();
    abstract void enviarNotificacaoCliente();

    private void monitorarEntregaProduto(){
        System.out.printf("3 - Monitorando tempo de entrega do produto %d adquirido para o cliente %s.\n", getCompra().id(),
                getCompra().cliente().nome());
    }

    /**
     * Simple Factory que instancia um objeto {@link EntregaCompra} conforme a {@link Compra.Origem}.
     * @param compra compra para iniciar o processo de entrega
     * @return uma instância de {@link EntregaCompra}
     */
    public static EntregaCompra newInstance(final Compra compra){
        return switch (compra.origem()) {
            case WEB_SITE -> new EntregaCompraWebSite(compra);
            case LOJA_FISICA -> new EntregaCompraLojaFisica(compra);
        };
    }
}
