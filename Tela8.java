import java.util.Scanner;

public class Tela8 {
    Scanner ler = new Scanner(System.in);
    
    public String pedirCor(String numero) {
        System.out.print("Digite a " + numero + " cor: ");
        return ler.next().toLowerCase();
    }
    
    public void exibirResultado(Cores8 cores) {
        System.out.println(cores.resultado);
    }
}