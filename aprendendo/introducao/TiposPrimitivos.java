package flamingo.aprendendo.introducao;

public class TiposPrimitivos {

    public static void main(String[] args) {
        // byte: -128 -127
        // short: -32.768 a 32.767
        // int: -2 bilhões a 2 bilhões
        // long: Para números inteiros muito grandes (usa um L no final do número)
        // double: Precisão dupla, sendo o padrão para decimais no Java.
        // float: Precisão simples  (usa um f no final, ex: 5.5f)
        // char: Guarda uma única letra ou símbolo em formato Unicode (ex.'A').
        // boolean: Guarda apenas dois valores: true (verdadeiro) ou false (falso)
        short idade = 21;
        int municipio = 1140000000;
        long contaBancaria = 999999999999999999L;
        float salario = 10.10f;
        double salarioExtra = 25000.50;
        char primeiraletraDoNome = 'R';
        boolean vaiPraFesta = false;
        System.out.println(vaiPraFesta);
        System.out.println("Minha idade é "+ idade);
        System.out.println("São Paulo (SP): Mais de " + municipio + "milhões de moradores.");
        System.out.println("Minha conta bancaria daqui a 5 anos" + contaBancaria);
        System.out.println("Meu salario depois de estudar com bigas é" + salario);
        System.out.println("PL caiu = " + salarioExtra);
    }
}
