package polimorfismo.main;

import polimorfismo.repository.BancoDados;
import polimorfismo.repository.MySQL;
import polimorfismo.repository.PostgreSQL;

public class InterfaceTeste {
    public static void main(String[] args) {
        BancoDados mySQL = new MySQL();
        BancoDados postgreSQL = new PostgreSQL();

        mySQL.salvar();
        postgreSQL.salvar();

    }
}
