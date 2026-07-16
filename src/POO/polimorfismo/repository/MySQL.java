package POO.polimorfismo.repository;

public class MySQL implements BancoDados{

    private String nome = "MySQL";
    private String suporte = "Oracle inc";
    private int porta = 3306;

    @Override
    public void salvar() {
        System.out.println("Salvando pelo banco de dados: ");
        System.out.println(this.toString());
    }

    @Override
    public void excluir() {
        System.out.println("Excluindo pelo banco de dados:  ");
        System.out.println(this.toString());
    }

    @Override
    public String toString() {
        return "MySQL{" +
                "nome = '" + this.nome + '\'' +
                ", suporte = '" + this.suporte + '\'' +
                ", porta = " + this.porta +
                '}';
    }
}
