public class App2 {
    public static void main(String[] args) {
        Tela2 terminal = new Tela2();
        Calculadora2 calc = new Calculadora2();
        Numeros2 numeros = new Numeros2();
        
        numeros.num1 = terminal.pedirNumero("Digite o primeiro número: ");
        numeros.num2 = terminal.pedirNumero("Digite o segundo número: ");
        calc.calcularSoma(numeros);
        terminal.exibirResultado(numeros);
    }
}