package Colecoes.arrayToList.main;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Integer> lista = new ArrayList<>();
        lista.add(1);
        lista.add(2);
        lista.add(3);

        //Lista para array
        Integer[] listToArray = lista.toArray(new Integer[0]);
        System.out.println(Arrays.toString(listToArray));

        System.out.println("_-_-_-_-_-_-_-_-_-_-_-_-");

        Integer[] vetor = {1, 2, 3};
        List<Integer> arrayToList = new ArrayList<>(Arrays.asList(vetor));
        arrayToList.add(4);
        System.out.println(arrayToList.toString());
        System.out.println(Arrays.toString(vetor));
    }
}
