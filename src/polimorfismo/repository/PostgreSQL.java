package polimorfismo.repository;

public class PostgreSQL implements BancoDados{
    @Override
    public void salvar() {
        System.out.println("Salvando pelo banco de dados postgre");
    }
}
