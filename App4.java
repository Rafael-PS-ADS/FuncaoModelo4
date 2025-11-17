public class App4 {
    public static void main(String[] args) {
        Tela4 terminal = new Tela4();
        Calculadora4 calc = new Calculadora4();
        Pedido4 pedido = new Pedido4();
        
        pedido.pequeno = terminal.pedirQuantidade("Pequeno");
        pedido.medio = terminal.pedirQuantidade("Médio");
        pedido.grande = terminal.pedirQuantidade("Grande");
        calc.calcularTotal(pedido);
        terminal.exibirResultado(pedido);
    }
}