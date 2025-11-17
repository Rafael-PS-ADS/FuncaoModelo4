public class App1 {
    public static void main(String[] args) {
        Tela1 terminal = new Tela1();
        Calculadora1 calc = new Calculadora1();
        Numero1 numero = new Numero1();
        
        numero.valor = terminal.pedirNumero();
        calc.calcularDobro(numero);
        terminal.exibirResultado(numero);
    }
}