package Colecoes.removeIndiceList.main;

import Colecoes.removeIndiceList.model.Manga;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Manga> mangas = new ArrayList<>();
        mangas.add(new Manga("Naruto", 20.3,  0));
        mangas.add(new Manga("One Piece", 12.5, 50));
        mangas.add(new Manga("Dragon Ball", 19.0, 90));
        mangas.add(new Manga("Bleach", 32.5, 0));


        // Irá causa error v
//        for (Manga manga : mangas){
//            if (manga.getQuantidade() == 0){
//                mangas.remove(manga);
//            }
//        }

            // Antes do java 8
//        Iterator<Manga> mangaIterator = mangas.iterator();
//        while (mangaIterator.hasNext()){
//            Manga manga = mangaIterator.next();
//            if (manga.getQuantidade() == 0){
//                mangaIterator.remove();
//            }
//        }
        System.out.println(mangas);
        // Depois do java 8
        mangas.removeIf(manga -> manga.getQuantidade() == 0);
        System.out.println(mangas);
    }
}
