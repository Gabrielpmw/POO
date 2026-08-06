package Colecoes.set.main;

import Colecoes.set.model.Manga;

import java.util.Comparator;
import java.util.NavigableSet;
import java.util.TreeSet;

class CelularPrecoComparator implements Comparator<Manga.Celular> {
    @Override
    public int compare(Manga.Celular o1, Manga.Celular o2) {
        return Double.compare(o1.getPreco(), o2.getPreco());
        //return o1.getPreco().compareTo(o2.getPreco());
    }
}

public class MainTree {
    public static void main(String[] args) {
        NavigableSet<Manga.Celular> celulares = new TreeSet<>(new CelularPrecoComparator());
        celulares.add(new Manga.Celular("Redmi note 9S", "d1f34", 10.0));
        celulares.add(new Manga.Celular("Redmi note 10S", "d2f34", 25.5));
        celulares.add(new Manga.Celular("Redmi note 11S", "d3f34", 25.5));
        celulares.add(new Manga.Celular("Redmi note 12S", "d4f34", 40.0));
        celulares.add(new Manga.Celular("Redmi note 13S", "d5f34", 51.4));
        celulares.add(new Manga.Celular("Redmi note 14S", "d6f34", 65.0));
        celulares.add(new Manga.Celular("Redmi note 15S", "d7f34", 80.0));
        celulares.add(new Manga.Celular("Redmi note 16S", "d8f34", 95.2));
        celulares.add(new Manga.Celular("Redmi note 17S", "d9f34", 120.0));
        celulares.add(new Manga.Celular("Redmi note 18S", "d0f34", 150.0));

        Manga.Celular celular = new Manga.Celular("Redmi note 19S", "d01f34", 51.0);

        // Retorna o maior elemento estritamente menor que o celular de referência.
        System.out.println(celulares.lower(celular));
        System.out.println("_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-");
        // Retorna o maior elemento menor ou igual ao celular de referência.
        System.out.println(celulares.floor(celular));
        System.out.println("_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-");
        // Retorna o menor elemento estritamente maior que o celular de referência.
        System.out.println(celulares.higher(celular));
        System.out.println("_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-");
        // Retorna o menor elemento maior ou igual ao celular de referência.
        System.out.println(celulares.ceiling(celular));
    }
}
