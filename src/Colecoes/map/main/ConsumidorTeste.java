package Colecoes.map.main;

import Colecoes.map.model.Consumidor;
import Colecoes.map.model.Manga;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ConsumidorTeste {
    public static void main(String[] args) {
        Consumidor consumidor1 = new Consumidor("Gabriel Vieira");
        Consumidor consumidor2 = new Consumidor("Milena Vieira");

        Manga manga1 = new Manga("One piece", 20.0);
        Manga manga2 = new Manga("Boku no hero", 15.2);
        Manga manga3 = new Manga("Dragon Ball", 10.9);
        Manga manga4 = new Manga("Bleach", 24.50);
        Manga manga5 = new Manga("Hajime no ippo", 7.9);
        Manga manga6 = new Manga("Final Space", 16.80);

        List<Manga> mangasConsumidor1 = List.of(manga1, manga3, manga5);
        List<Manga> mangasConsumidor2 = List.of(manga2, manga4, manga6);


        Map<Consumidor, List<Manga>> consumidorManga = new HashMap<>();
        consumidorManga.put(consumidor1, mangasConsumidor1);
        consumidorManga.put(consumidor2, mangasConsumidor2);

        for (Map.Entry<Consumidor, List<Manga>> entry : consumidorManga.entrySet()){
            System.out.println("Respectivos mangá do consumidor " + entry.getKey().getNome() + ": ");
            for (Manga manga : entry.getValue()){
                System.out.println(manga);
            }
        }
    }
}
