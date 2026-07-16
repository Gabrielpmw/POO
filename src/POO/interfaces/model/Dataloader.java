package POO.interfaces.model;

import java.util.List;

public interface Dataloader {
    void load(List<Pessoa> pessoas);
    void excluir(List<Pessoa> pessoas, int id);
    Pessoa procurar(List<Pessoa> pessoas, int id);
    void add(List<Pessoa> pessoas, Pessoa pessoa);
    default void imprime(){
        System.err.println("SAI DAQUI!!!!!!!!!!!!!!!!!");
    }
}
