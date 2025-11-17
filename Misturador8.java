public class Misturador8 {
    public void misturarCores(Cores8 cores) {
        if (!ehCorPrimaria(cores.cor1) || !ehCorPrimaria(cores.cor2)) {
            cores.resultado = "Apenas cores primárias são aceitas";
            return;
        }
        
        if (cores.cor1.equals(cores.cor2)) {
            cores.resultado = "A combinação das cores é: " + capitalizar(cores.cor1);
            return;
        }
        
        if ((cores.cor1.equals("vermelho") && cores.cor2.equals("azul")) || 
            (cores.cor1.equals("azul") && cores.cor2.equals("vermelho"))) {
            cores.resultado = "A combinação das cores é roxo";
        } else if ((cores.cor1.equals("vermelho") && cores.cor2.equals("amarelo")) || 
                   (cores.cor1.equals("amarelo") && cores.cor2.equals("vermelho"))) {
            cores.resultado = "A combinação das cores é laranja";
        } else if ((cores.cor1.equals("azul") && cores.cor2.equals("amarelo")) || 
                   (cores.cor1.equals("amarelo") && cores.cor2.equals("azul"))) {
            cores.resultado = "A combinação das cores é verde";
        } else {
            cores.resultado = "Combinação inválida";
        }
    }
    
    private boolean ehCorPrimaria(String cor) {
        return cor.equals("vermelho") || cor.equals("azul") || cor.equals("amarelo");
    }
    
    private String capitalizar(String texto) {
        return texto.substring(0, 1).toUpperCase() + texto.substring(1);
    }
}