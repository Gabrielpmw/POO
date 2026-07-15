package polimorfismo.main;

import interfaces.model.Pessoa;
import polimorfismo.model.Celular;
import polimorfismo.model.Computador;
import polimorfismo.model.Produto;
import polimorfismo.model.Tomate;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Produto> listaProdutos = new ArrayList<>();

        // Adicionando 3 instâncias de Computador
        listaProdutos.add(new Computador("Notebook Dell", 4000.0));
        listaProdutos.add(new Computador("MacBook Air", 8000.0));
        listaProdutos.add(new Computador("PC Gamer", 5500.0));

        // Adicionando 3 instâncias de Celular
        listaProdutos.add(new Celular("iPhone 15", 5000.0));
        listaProdutos.add(new Celular("Samsung S23", 4000.0));
        listaProdutos.add(new Celular("Motorola Edge", 2500.0));

        //Adicionando tomate
        listaProdutos.add(new Tomate("Tomate cereja", 15));
        listaProdutos.add(new Tomate("Tomate Siciliano", 15));

        listarProdutos(listaProdutos);
    }

    public static void listarProdutos(List<Produto> produtos){
        for (Produto produto : produtos){
            if (produto instanceof Computador){
                Computador computador = (Computador) produto;
                System.out.println(computador);
            } else if (produto instanceof Celular) {
                Celular celular = (Celular) produto;
                System.out.println(celular);
            } else if (produto instanceof  Tomate) {
                Tomate tomate = (Tomate) produto;
                System.out.println(tomate);
            }
        }
    }
}
