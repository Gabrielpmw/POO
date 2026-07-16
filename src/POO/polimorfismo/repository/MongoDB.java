package POO.polimorfismo.repository;

public class MongoDB implements BancoDados{

    private String nome = "MongoDB";
    private String suporte = "MongoDB inc";
    private int porta = 27017;

    @Override
    public void salvar() {
        System.out.println("Salvando peo banco de dados: ");
        System.out.println(this.toString());
    }

    @Override
    public void excluir() {
        System.out.println("Excluindo pelo banco de dados: ");
        System.out.println(this.toString());
    }

    @Override
    public String toString() {
        return "MongoDB{" +
                "nome = '" + this.nome + '\'' +
                ", suporte = '" + this.suporte + '\'' +
                ", porta = " + this.porta +
                '}';
    }
}
