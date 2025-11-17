public class App10 {
    public static void main(String[] args) {
        Tela10 terminal = new Tela10();
        Contador10 contador = new Contador10();
        Contagem10 contagem = new Contagem10();
        
        contagem.inicio = terminal.pedirNumero("Digite o número de início: ");
        contagem.fim = terminal.pedirNumero("Digite o número de fim: ");
        
        contador.executarContagem(contagem, terminal);
    }
}