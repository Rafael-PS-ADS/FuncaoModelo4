public class Boletim7 {
    public void calcularMedia(Aluno7 aluno) {
        aluno.media = (aluno.nota1 + aluno.nota2 + aluno.nota3) / 3;
    }
    
    public void verificarSituacao(Aluno7 aluno) {
        if (aluno.media >= 9.0) {
            aluno.situacao = "Aprovado com Sucesso";
        } else if (aluno.media >= 6.0) {
            aluno.situacao = "Aprovado";
        } else {
            aluno.situacao = "Reprovado";
        }
    }
}