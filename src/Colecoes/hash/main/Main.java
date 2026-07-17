package Colecoes.hash.main;

import Colecoes.hash.model.Cachorro;
import Colecoes.hash.model.Pessoa;

public class Main {
    public static void main(String[] args) {
//        Cachorro cachorro = new Cachorro("Scoth", "Salsicha", 'M');
//        System.out.println(cachorro);
//
//        System.out.println(cachorro.hashCode());

        Pessoa pessoa = new Pessoa("Gabriel", 21, 'M', "123456789");

        System.out.println(pessoa.hashCode());
    }
}
