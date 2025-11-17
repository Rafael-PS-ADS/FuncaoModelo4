public class App5 {
    public static void main(String[] args) {
        Tela5 terminal = new Tela5();
        Conversor5 conv = new Conversor5();
        DiaSemana5 dia = new DiaSemana5();
        
        dia.numero = terminal.pedirDia();
        conv.converterDia(dia);
        terminal.exibirResultado(dia);
    }
}