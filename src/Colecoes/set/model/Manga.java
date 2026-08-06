package Colecoes.set.model;

import java.util.Objects;

public class Manga {
    private String nome;
    private Double preco;
    private Integer quantidade;

    public Manga(String nome, Double preco, Integer quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    @Override
    public String toString() {
        return "Manga{" +
                "nome='" + nome + '\'' +
                ", preco=" + preco +
                ", quantidade=" + quantidade +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Manga manga = (Manga) o;
        return Objects.equals(nome, manga.nome) && Objects.equals(preco, manga.preco) && Objects.equals(quantidade, manga.quantidade);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome, preco, quantidade);
    }

    public static class Celular {
        private String nome;
        private String serialNumber;
        private Double preco;

        public Celular(String nome, String serialNumber, Double preco) {
            this.nome = nome;
            this.serialNumber = serialNumber;
            this.preco = preco;
        }

        @Override
        public boolean equals(Object o) {
            if (o == null || getClass() != o.getClass()) return false;
            Celular celular = (Celular) o;
            return Objects.equals(nome, celular.nome) && Objects.equals(serialNumber, celular.serialNumber) && Objects.equals(preco, celular.preco);
        }

        @Override
        public int hashCode() {
            return Objects.hashCode(serialNumber);
        }

        @Override
        public String toString() {
            return "Celular{" +
                    "nome = '" + nome + '\'' +
                    ", serialNumber = '" + serialNumber + '\'' +
                    ", preço = " + preco +
                    '}';
        }

        public String getNome() {
            return nome;
        }

        public void setNome(String nome) {
            this.nome = nome;
        }

        public String getSerialNumber() {
            return serialNumber;
        }

        public void setSerialNumber(String serialNumber) {
            this.serialNumber = serialNumber;
        }

        public Double getPreco() {
            return preco;
        }

        public void setPreco(Double preco) {
            this.preco = preco;
        }
    }
}
