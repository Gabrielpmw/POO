package Colecoes.sorting.model;

import java.util.Objects;

public class Manga implements Comparable<Manga>{
    private Integer id;
    private String nome;
    private Double preco;

    public Manga(Integer id, String nome, Double preco) {
        Objects.requireNonNull(id);
        Objects.requireNonNull(nome);

        this.id = id;
        this.nome = nome;
        this.preco = preco;
    }

    @Override
    public String toString() {
        return "Manga{" +
                "id = " + id +
                ", nome = '" + nome + '\'' +
                ", preco = " + preco +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Manga manga = (Manga) o;
        return (Objects.equals(id, manga.id) && Objects.equals(nome, manga.nome) && Objects.equals(preco, manga.preco));
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nome, preco);
    }

    @Override
    public int compareTo(Manga o) {
        // negativo se o this < o
        // se this == o, retorna 0
        // positivo se this > o

//        if (this.id < o.getId()){
//            return -1;
//        } else if (this.id.equals(o.getId())) {
//            return 0;
//        }else {
//            return 1;
//        }

        return this.id.compareTo(o.getId());
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }
}
