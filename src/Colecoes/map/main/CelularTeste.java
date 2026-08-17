package Colecoes.map.main;

import Colecoes.map.model.Celular;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class CelularTeste {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Celular celular1 = new Celular("Redmi note 12S", "d9f34", 51.4);
        Celular celular2 = new Celular("Redmi note 13S", "d2f34", 2.5);
        Celular celular3 = new Celular("Redmi note 10S", "d6f34", 80.0);
        Celular celular4 = new Celular("Redmi note 11S", "d4f34", 50.0);
        Celular celular5 = new Celular("Redmi note 11S", "batatinha", 500.0);

//        Map<String, Celular> estoqueCelular = new HashMap<>();

        Map<String, Celular> estoqueCelular = Map.of(celular1.getSerial(), celular1, celular2.getSerial(), celular2, celular3.getSerial(), celular3, celular4.getSerial(), celular4, celular5.getSerial(), celular5);

//        estoqueCelular.put(celular1.getSerial(), celular1);
//        estoqueCelular.put(celular2.getSerial(), celular2);
//        estoqueCelular.put(celular3.getSerial(), celular3);
//        estoqueCelular.put(celular4.getSerial(), celular4);
//        estoqueCelular.put(celular5.getSerial(), celular5);


//        System.out.println("Digite um serial de celular para buscar suas informações: ");
//        Celular celular = estoqueCelular.get(scanner.nextLine());
//q
//        System.out.println("Era esse o celular? ");
//        System.out.println(celular);

        for (Map.Entry<String, Celular> entry : estoqueCelular.entrySet()){
            System.out.println("Número de série: " + entry.getKey());
            System.out.println(entry.getValue());
        }
    }
}
