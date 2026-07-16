package POO.arrayObjeto.model;

public class Time {
    private String nome;
    private int anoCriacao;
    private Jogador[] jogadores = new Jogador[3];

    public Time(String nome, int anoCriacao) {
        this.nome = nome;
        this.anoCriacao = anoCriacao;
    }

    public void addJogador(Jogador... jogador){
        this.jogadores = jogador;
    }

    public void jogadoresTime(){
        for (Jogador jogador : jogadores){
            System.out.println(jogador);
        }
    }

    @Override
    public String toString() {
        return "Time {" +
                "\n\tNome:            " + nome +
                "\n\tAno de Criação:  " + anoCriacao +
                "\n}";
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getAnoCriacao() {
        return anoCriacao;
    }

    public void setAnoCriacao(int anoCriacao) {
        this.anoCriacao = anoCriacao;
    }

    public Jogador[] getJogadores() {
        return jogadores;
    }

    public void setJogadores(Jogador[] jogadores) {
        this.jogadores = jogadores;
    }
}
