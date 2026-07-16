package POO.metodos.model;

public class Calculadora {
    public double soma(double a, double b){

        return a + b;
    }

    public double subtracao(double a, double b){

        return a - b;
    }

    public double multiplicacao(double a, double b){

        return a * b;
    }

    public double divisao(double a, double b){

        if (b == 0){
            throw new ArithmeticException("Não é possível fazer divisão por 0");
        }

        return a / b;
    }

    public static void divisao2(double a, double b){

        if (b == 0){
            System.err.println("Não existe divisão por 0");
            return;
        }

        System.out.println(a/b);
    }

}
