package POO.excecao.main;

import java.io.IOException;

public class ExceptionTeste02 {
    public static void main(String[] args) {
        try {
            divisao(15, 0);

        }catch (IOException e){
            e.printStackTrace();
        }
    }

    public static double divisao(double a, double b)throws IOException {
        return a / b;
    }

    public static double divisao2(double a, double b){
        if (b == 0){
            throw new ArithmeticException("Não é possível dividir por 0");
        }

        return a / b;
    }
}
