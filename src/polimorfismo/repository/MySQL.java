package polimorfismo.repository;

public class MySQL implements BancoDados{
    @Override
    public void salvar() {
        System.out.println("Salvando pelo MySQL");
    }
}
