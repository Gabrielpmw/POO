package POO.interfaces.main;

import POO.interfaces.model.DataBase;
import POO.interfaces.model.Dataloader;
import POO.interfaces.model.Pessoa;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Dataloader dataBase = new DataBase();

        Pessoa pessoa1 = new Pessoa("Gabriel", 20, 'M');
        Pessoa pessoa2 = new Pessoa("Milena", 21, 'F');
        Pessoa pessoa3 = new Pessoa("Felipe", 8, 'M');
        Pessoa pessoa4 = new Pessoa("Ricardo", 21, 'M');
        List<Pessoa> pessoas = new ArrayList<>(List.of(pessoa1, pessoa2, pessoa3));



        dataBase.load(pessoas);
        System.out.println("***************************");
        System.out.println(dataBase.procurar(pessoas, 1));
        System.out.println("***************************");
        dataBase.add(pessoas, pessoa4);
        System.out.println(dataBase.procurar(pessoas, 4));
        System.out.println("***************************");
        dataBase.excluir(pessoas, 1);
        System.out.println("***************************");
        dataBase.load(pessoas);
        System.out.println("***************************");
        dataBase.imprime();

    }
}
