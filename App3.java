public class App3 {
    public static void main(String[] args) {
        Tela3 terminal = new Tela3();
        Calculadora3 calc = new Calculadora3();
        Notas3 notas = new Notas3();
        
        notas.nota1 = terminal.pedirNota(1);
        notas.nota2 = terminal.pedirNota(2);
        notas.nota3 = terminal.pedirNota(3);
        calc.calcularMedia(notas);
        terminal.exibirResultado(notas);
    }
}