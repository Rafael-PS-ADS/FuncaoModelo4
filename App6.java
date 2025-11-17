public class App6 {
    public static void main(String[] args) {
        Tela6 terminal = new Tela6();
        Cinema6 cinema = new Cinema6();
        Ingressos6 ingressos = new Ingressos6();
        
        ingressos.tipo = terminal.pedirTipo();
        ingressos.quantidade = terminal.pedirQuantidade();
        cinema.calcularTotal(ingressos);
        terminal.exibirResultado(ingressos);
    }
}