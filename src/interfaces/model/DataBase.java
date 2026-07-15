package interfaces.model;

import java.util.ArrayList;
import java.util.List;

public class DataBase implements Dataloader {



    @Override
    public void load(List<Pessoa> pessoas) {
        System.out.println("Carregando dados das pessoas...");

        if (pessoas.isEmpty()) {
            System.err.println("Lista está vazia. Adicione valores");
            return;
        }

        for (Pessoa pessoa : pessoas) {
            System.out.println(pessoa);
        }
    }

    @Override
    public void excluir(List<Pessoa> pessoas, int id) {
        boolean removido = pessoas.removeIf(p -> p.getId() == id);

        if (removido){
            System.out.println("Pessoa removida com sucesso");
        }else {
            System.err.println("Pessoa não encontrada");
        }
    }

    @Override
    public Pessoa procurar(List<Pessoa> pessoas, int id) {
        for (Pessoa pessoa : pessoas) {
            if (pessoa.getId() == id) {
                return pessoa;
            }
        }
        System.err.println("Pessoa não encontrada");
        return null;
    }

    @Override
    public void add(List<Pessoa> pessoas, Pessoa pessoa) {
        if (pessoas == null || pessoa == null) {
            System.err.println("Lista vazia ou objeto vazio");
        } else {
            pessoas.add(pessoa);
        }
    }

    @Override
    public void imprime() {
        Dataloader.super.imprime();
        System.out.println("Dentro da implementação");
    }
}
