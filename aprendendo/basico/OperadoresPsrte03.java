package flamingo.aprendendo.basico;

public class OperadoresPsrte03 {
    public static void main(String[] args) {
        /*
        * && AND -> E
        * || OR -> OU
        * ! NOT -> NÃO
        * */

        byte idade = 127;
        boolean isCNH = true;

        boolean isEStaNaLeiParaDirigir = idade >= 18 && isCNH == true;

        System.out.println(isEStaNaLeiParaDirigir);
    }
}