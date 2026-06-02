public class Main {
    public static void main(String[] args) {

        // ===================== FILA DE CLIENTES =====================
        System.out.println("========== FILA DE CLIENTES ==========");
        Fila<Cliente> filaClientes = new Fila<>();

        filaClientes.adicionar(new Cliente("Ana Silva", "111.222.333-44"));
        filaClientes.adicionar(new Cliente("Bruno Costa", "555.666.777-88"));
        filaClientes.adicionar(new Cliente("Carla Dias", "999.000.111-22"));

        System.out.println("\n--- Todos os clientes na fila ---");
        filaClientes.listar();

        System.out.println("\nPrimeiro da fila: " + filaClientes.primeiro());

        System.out.println("\nRemovendo próximo: " + filaClientes.proximo());

        System.out.println("\n--- Clientes restantes ---");
        filaClientes.listar();

        System.out.println("Quantidade: " + filaClientes.quantidade());

        // ===================== FILA DE CHAMADOS =====================
        System.out.println("\n========== FILA DE CHAMADOS ==========");
        Fila<Chamado> filaChamados = new Fila<>();

        filaChamados.adicionar(new Chamado(101, "Erro no sistema de login"));
        filaChamados.adicionar(new Chamado(102, "Lentidão no servidor"));
        filaChamados.adicionar(new Chamado(103, "Falha no relatório mensal"));

        System.out.println("\n--- Todos os chamados na fila ---");
        filaChamados.listar();

        System.out.println("\nPrimeiro da fila: " + filaChamados.primeiro());

        System.out.println("\nRemovendo próximo: " + filaChamados.proximo());

        System.out.println("\n--- Chamados restantes ---");
        filaChamados.listar();

        System.out.println("Quantidade: " + filaChamados.quantidade());

        // ===================== FILA DE PEDIDOS =====================
        System.out.println("\n========== FILA DE PEDIDOS ==========");
        Fila<Pedido> filaPedidos = new Fila<>();

        filaPedidos.adicionar(new Pedido(1001, 250.00));
        filaPedidos.adicionar(new Pedido(1002, 89.90));
        filaPedidos.adicionar(new Pedido(1003, 1200.50));

        System.out.println("\n--- Todos os pedidos na fila ---");
        filaPedidos.listar();

        System.out.println("\nPrimeiro da fila: " + filaPedidos.primeiro());

        System.out.println("\nRemovendo próximo: " + filaPedidos.proximo());

        System.out.println("\n--- Pedidos restantes ---");
        filaPedidos.listar();

        System.out.println("Quantidade: " + filaPedidos.quantidade());
    }
}
