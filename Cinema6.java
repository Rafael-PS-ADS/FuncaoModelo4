public class Cinema6 {
    private final double PRECO_INTEIRA = 28.50;
    private final double PRECO_MEIA = 28.50 / 2;
    
    public void calcularTotal(Ingressos6 ingressos) {
        if (ingressos.tipo.equals("meia")) {
            ingressos.total = ingressos.quantidade * PRECO_MEIA;
        } else {
            ingressos.total = ingressos.quantidade * PRECO_INTEIRA;
        }
    }
}