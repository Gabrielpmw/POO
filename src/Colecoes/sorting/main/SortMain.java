package Colecoes.sorting.main;

import Colecoes.sorting.model.Manga;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class MangaByIdComparator implements Comparator<Manga> {
    @Override
    public int compare(Manga manga1, Manga manga2) {
        return manga1.getPreco().compareTo(manga2.getPreco());
    }
}

public class SortMain {
    public static void main(String[] args) {
        List<Manga> mangas = new ArrayList<>();
        mangas.add(new Manga(18, "Hajime no ippo", 20.0));
        mangas.add(new Manga(42, "One Piece", 50.0));
        mangas.add(new Manga(6,"Dragon Ball", 90.0));

        System.out.println(mangas);
        System.out.println("--------------------------------------------------------------------------------------------------------");
        Collections.sort(mangas);
        System.out.println(mangas);

        Collections.sort(mangas, new MangaByIdComparator());
        System.out.println(mangas);


    }
}
