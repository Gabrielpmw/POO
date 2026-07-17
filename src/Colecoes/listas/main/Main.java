package Colecoes.listas.main;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> nomes1 = new ArrayList<>();
        nomes1.add("Gabriel");
        nomes1.add("Milena");

        for (String nome : nomes1){
            System.out.println(nome);
        }

        System.out.println("*************************");

        nomes1.add("Felipe");

        for (int x = 0; x < nomes1.size(); x++){
            System.out.println(nomes1.get(x));
        }

        List<String> nomes2 = new ArrayList<>();
        nomes2.add("Ricardo");
        nomes2.add("Kauan");

        for (String nome : nomes2){
            System.out.println(nome);
        }

        nomes1.addAll(nomes2);

        System.out.println(nomes1);
    }
}
