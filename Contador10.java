public class Contador10 {
    public void executarContagem(Contagem10 contagem, Tela10 terminal) {
        System.out.println("Contagem regressiva:");
        for (int i = contagem.inicio; i >= contagem.fim; i--) {
            terminal.exibirNumero(i);
        }
    }
}