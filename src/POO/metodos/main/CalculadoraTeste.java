package POO.metodos.main;

import POO.metodos.model.Calculadora;

public class CalculadoraTeste {
    public static void main(String[] args) {
        Calculadora calculadora = new Calculadora();

//        System.out.println("2 + 4 = " + calculadora.soma(2, 4));
//        System.out.println("4 - 2 = " + calculadora.subtracao(4, 2));
//        System.out.println("2 * 4 = " + calculadora.multiplicacao(2, 4));
//        System.out.println("4 / 2 = " + calculadora.divisao(4, 2));

        Calculadora.divisao2(4, 0);
    }
}
