package POO.polimorfismo.main;

import POO.polimorfismo.repository.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

public class InterfaceTeste {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int minimo = 1;
        int maximo = 4;

        BancoDados mySQL = new MySQL();
        BancoDados postgreSQL = new PostgreSQL();
        BancoDados oracleSQL = new OracleSQL();
        BancoDados mongoDB = new MongoDB();

        List<BancoDados> bancoDados = new ArrayList<>(List.of(mySQL, postgreSQL, oracleSQL, mongoDB));

        boolean loop = true;

        do {
            int numeroAleatorio = ThreadLocalRandom.current().nextInt(minimo, maximo);
            if (numeroAleatorio % 2 == 0){
                bancoDados.get(numeroAleatorio).salvar();
            }else {
                bancoDados.get(numeroAleatorio).excluir();
            }

            System.out.println("Digite 0 para sair do loop");
            int num = scanner.nextInt();
            scanner.nextLine();

            if (num == 0) loop = false;
        }while (loop);

        //mySQL.salvar();
        //postgreSQL.salvar();
        //System.out.println("###############################");
        mySQL = new PostgreSQL();
        //mySQL.salvar();
        postgreSQL = new MySQL();
        //postgreSQL.salvar();

    }
}
