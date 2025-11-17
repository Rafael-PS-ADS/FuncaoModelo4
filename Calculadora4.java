public class Calculadora4 {
    private final double PRECO_P = 13.50;
    private final double PRECO_M = 15.00;
    private final double PRECO_G = 17.50;
    
    public void calcularTotal(Pedido4 pedido) {
        pedido.total = (pedido.pequeno * PRECO_P) + 
                      (pedido.medio * PRECO_M) + 
                      (pedido.grande * PRECO_G);
    }
}