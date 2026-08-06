package Colecoes.map.model;

import java.util.Objects;

public class Celular {
    private String nome;
    private String serial;
    private Double valor;

    public Celular(String nome, String serial, Double valor) {
        this.nome = nome;
        this.serial = serial;
        this.valor = valor;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Celular celular = (Celular) o;
        return Objects.equals(nome, celular.nome) && Objects.equals(serial, celular.serial) && Objects.equals(valor, celular.valor);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome, serial);
    }

    @Override
    public String toString() {
        return "Celular {" +
                "nome = '" + nome + '\'' +
                ", valor = " + valor +
                '}';
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSerial() {
        return serial;
    }
}
