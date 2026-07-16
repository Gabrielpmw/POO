package POO.polimorfismo.repository;

public class PostgreSQL implements BancoDados{

    private String nome = "PostgreSQL";
    private String suporte = "comunidade";
    private int porta = 5432;

    @Override
    public void salvar() {
        System.out.println("Salvando pelo banco de dados: ");
        System.out.println(this.toString());
    }

    @Override
    public void excluir() {
        System.out.println("Excluindo pelo banco de dados: ");
        System.out.println(this.toString());
    }

    @Override
    public String toString() {
        return "PostgreSQL{" +
                "nome = '" + this.nome + '\'' +
                ", suporte = '" + this.suporte + '\'' +
                ", porta = " + this.porta +
                '}';
    }
}
