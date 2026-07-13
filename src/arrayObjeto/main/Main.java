package arrayObjeto.main;

import arrayObjeto.model.Jogador;
import arrayObjeto.model.Time;

public class Main {
    public static void main(String[] args) {
        Time barcelona = new Time("Barcelona", 1899);
        Jogador j1 = new Jogador("Romário", "Atacante", barcelona);
        Jogador j2 = new Jogador("Ronaldo Fenômeno", "Atacante", barcelona);
        Jogador j3 = new Jogador("Ronaldinho Gaúcho", "Meia", barcelona);

        Time realMadrid = new Time("Real Madrid", 1902);
        Jogador j4 = new Jogador("Roberto Carlos", "Lateral Esquerdo", realMadrid);
        Jogador j5 = new Jogador("Marcelo", "Lateral Esquerdo", realMadrid);
        Jogador j6 = new Jogador("Vini Jr", "Atacante", realMadrid);

        barcelona.addJogador(j1, j2, j3);
        realMadrid.addJogador(j4, j5, j6);

        barcelona.jogadoresTime();
        System.out.println("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
        realMadrid.jogadoresTime();
    }
}
