package Colecoes.equals.main;

import Colecoes.equals.model.Pessoa;

public class EqualsTeste01 {
    public static void main(String[] args) {
        Pessoa pessoa1 = new Pessoa("Gabriel", 20, 'M', "123456789");
        Pessoa pessoa2 = new Pessoa("Milena", 21, 'F', "23456789");

        System.out.println(pessoa1.equals(pessoa2));
    }
}
