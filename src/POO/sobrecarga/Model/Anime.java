package POO.sobrecarga.Model;

public class Anime {
    private String nome;
    private int anoPublicacao;
    private String genero;

    public Anime(String nome, int anoPublicacao) {
        this.nome = nome;
        this.anoPublicacao = anoPublicacao;
    }

    public Anime(String nome, int anoPublicacao, String genero) {
        this(nome, anoPublicacao);
        this.genero = genero;
    }

    @Override
    public String toString() {
        return "Anime {" +
                "nome = '" + nome + '\'' +
                ", ano de publicação = " + anoPublicacao +
                ", gênero = '" + genero + '\'' +
                '}';
    }

    public void init(String nome, int anoPublicacao){
        System.out.println("Nome: " + nome);
        System.out.println("ano de publicação: " + anoPublicacao);
    }

    public void init(String nome, int anoPublicacao, String genero){
        init(nome, anoPublicacao);
        System.out.println("Gênero: " + genero);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(int anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }
}
