import java.util.Scanner;

public class Tela1 {
    Scanner ler = new Scanner(System.in);
    
    public int pedirNumero() {
        System.out.print("Digite um número: ");
        return ler.nextInt();
    }
    
    public void exibirResultado(Numero1 numero) {
        System.out.println("O dobro de " + numero.valor + " é " + numero.dobro);
    }
}