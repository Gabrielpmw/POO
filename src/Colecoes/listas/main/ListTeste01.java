package Colecoes.listas.main;

import Colecoes.listas.model.Pessoa;

import java.util.ArrayList;
import java.util.List;

public class ListTeste01 {
    public static void main(String[] args) {
        Pessoa pessoa1 = new Pessoa("Gabriel", 20);
        Pessoa pessoa2 = new Pessoa("Milena", 21);
        Pessoa pessoa3 = new Pessoa("Felipe", 8);

        List<Pessoa> pessoas = new ArrayList<>();
        pessoas.add(pessoa1);
        pessoas.add(pessoa2);
        pessoas.add(pessoa3);
        // pessoas.clear(); deletar itens da lista
        for (Pessoa pessoa : pessoas) {
            System.out.println(pessoa);
        }

        Pessoa pessoa4 = new Pessoa("Ricardo", 22);
//        System.out.println(pessoas.contains(pessoa4));
//        pessoas.add(pessoa4);
//        System.out.println(pessoas.contains(pessoa4));

        System.out.println(pessoas.indexOf(pessoa1));
        pessoas.add(0, pessoa4);
        System.out.println(pessoas.indexOf(pessoa4));
        System.out.println(pessoas.indexOf(pessoa1));

    }
}
