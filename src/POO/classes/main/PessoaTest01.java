package POO.classes.main;

import POO.classes.model.Pessoa;

import java.util.ArrayList;
import java.util.List;

public class PessoaTest01 {
    public static void main(String[] args) {
        Pessoa pessoa1 = new Pessoa("Gabriel", 20, 'M');
        Pessoa pessoa2 = new Pessoa("Milena", 20, 'F');
        Pessoa pessoa3 = new Pessoa("Ricardo", 21, 'M');
        Pessoa pessoa4 = new Pessoa("Kauan", 20, 'M');

        List<Pessoa> pessoas = new ArrayList<>();
        pessoas.add(pessoa1);
        pessoas.add(pessoa2);
        pessoas.add(pessoa3);
        pessoas.add(pessoa4);

        int x = 1;

        for (Pessoa pessoa : pessoas){
            ++x;
            System.out.println("Pessoa 0" + x + ":");
            System.out.println("nome: " + pessoa.getNome());
            System.out.println("idade: " + pessoa.getIdade());
            System.out.println("sexo: " + pessoa.getSexo());
            System.out.println("===========================");
        }
    }
}
