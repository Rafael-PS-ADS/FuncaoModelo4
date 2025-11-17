public class App7 {
    public static void main(String[] args) {
        Tela7 terminal = new Tela7();
        Boletim7 boletim = new Boletim7();
        Aluno7 aluno = new Aluno7();
        
        aluno.nota1 = terminal.pedirNota(1);
        aluno.nota2 = terminal.pedirNota(2);
        aluno.nota3 = terminal.pedirNota(3);
        
        boletim.calcularMedia(aluno);
        boletim.verificarSituacao(aluno);
        terminal.exibirResultado(aluno);
    }
}