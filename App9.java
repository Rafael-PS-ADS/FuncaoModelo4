public class App9 {
    public static void main(String[] args) {
        Tela9 terminal = new Tela9();
        Vestibular9 vestibular = new Vestibular9();
        Candidato9 candidato = new Candidato9();
        
        candidato.nota = terminal.pedirValor("Digite a nota do candidato: ");
        candidato.corte = terminal.pedirValor("Digite a nota de corte: ");
        candidato.minima = terminal.pedirValor("Digite a nota mínima para aprovação: ");
        
        vestibular.verificarSituacao(candidato);
        terminal.exibirResultado(candidato);
    }
}