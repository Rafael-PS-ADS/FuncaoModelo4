public class App8 {
    public static void main(String[] args) {
        Tela8 terminal = new Tela8();
        Misturador8 misturador = new Misturador8();
        Cores8 cores = new Cores8();
        
        cores.cor1 = terminal.pedirCor("primeira");
        cores.cor2 = terminal.pedirCor("segunda");
        misturador.misturarCores(cores);
        terminal.exibirResultado(cores);
    }
}