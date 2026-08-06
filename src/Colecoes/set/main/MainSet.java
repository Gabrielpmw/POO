package Colecoes.set.main;

import Colecoes.removeIndiceList.model.Manga;

import java.util.HashSet;
import java.util.Set;

public class MainSet {
    public static void main(String[] args) {
        Set<Manga> mangas = new HashSet<>();
        mangas.add(new Manga("Naruto", 20.3,  0));
        mangas.add(new Manga("One Piece", 12.5, 50));
        mangas.add(new Manga("Dragon Ball", 19.0, 90));
        mangas.add(new Manga("Bleach", 32.5, 0));
        mangas.add(new Manga("Bleach", 32.5, 0));

        System.out.println(mangas);
    }
}
