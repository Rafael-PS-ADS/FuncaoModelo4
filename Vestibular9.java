public class Vestibular9 {
    public void verificarSituacao(Candidato9 candidato) {
        if (candidato.nota < candidato.corte) {
            candidato.situacao = "Candidato não passou";
        } else if (candidato.nota >= candidato.minima) {
            candidato.situacao = "Candidato aprovado";
        } else {
            candidato.situacao = "Candidato está na lista de espera";
        }
    }
}