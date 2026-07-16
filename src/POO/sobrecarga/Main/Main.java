package POO.sobrecarga.Main;

import POO.sobrecarga.Model.Anime;

public class Main {
    public static void main(String[] args) {
        Anime anime1 = new Anime("Jojo Aventures", 1971, "Aventura");
        Anime anime2 = new Anime("One Piece", 1997);

        System.out.println(anime1);
        System.out.println("*****************");
        System.out.println(anime2);

//        anime.init("Jojo Adventuraes", 1971);
//        System.out.println("*************************");
//        anime.init("One Piece", 1997, "Ação");
    }
}
