package POO.metodos.main;

public class VarArg {
    public static void main(String[] args) {
       // somaArray(1, 3, 5, 7, 9);

        mostrarArray(1, 3, 5, 7, 9);
    }

    public static void somaArray(int... numeros){
        int soma = 0;
        for (int numero : numeros){
            soma += numero;
        }

        System.out.println("Soma de todas os valores deu o resultado de: " + soma);
    }

    public static void mostrarArray(int... array){
        for (int numero : array){
            System.out.print(numero + " ");
        }
    }
}
