package POO.polimorfismo.repository;

public class OracleSQL implements BancoDados{

    private String nome = "OracleSQL";
    private String suporte = "Oracle inc";
    private int porta = 1521;

    @Override
    public void salvar() {
        System.out.println("Salvando pelo banco de dados: ");
        System.out.println(this.toString());
    }

    @Override
    public void excluir() {
        System.out.println("Exclindo pelo banco de dados: ");
        System.out.println(this.toString());
    }

    @Override
    public String toString() {
        return "OracleSQL{" +
                "nome = '" + this.nome + '\'' +
                ", suporte = '" + this.suporte + '\'' +
                ", porta = " + this.porta +
                '}';
    }
}
