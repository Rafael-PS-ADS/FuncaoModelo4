public class Conversor5 {
    public void converterDia(DiaSemana5 dia) {
        switch(dia.numero) {
            case 0: dia.extenso = "Domingo"; break;
            case 1: dia.extenso = "Segunda-feira"; break;
            case 2: dia.extenso = "Terça-feira"; break;
            case 3: dia.extenso = "Quarta-feira"; break;
            case 4: dia.extenso = "Quinta-feira"; break;
            case 5: dia.extenso = "Sexta-feira"; break;
            case 6: dia.extenso = "Sábado"; break;
            default: dia.extenso = "Dia da semana inválido";
        }
    }
}