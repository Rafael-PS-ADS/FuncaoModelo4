import java.util.Scanner;

public class Tela2 {
    Scanner ler = new Scanner(System.in);
    
    public int pedirNumero(String mensagem) {
        System.out.print(mensagem);
        return ler.nextInt();
    }
    
    public void exibirResultado(Numeros2 numeros) {
        System.out.println("A soma de " + numeros.num1 + " + " + numeros.num2 + " é " + numeros.soma);
    }
}