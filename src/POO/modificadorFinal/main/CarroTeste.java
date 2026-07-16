package POO.modificadorFinal.main;

import POO.modificadorFinal.model.Carro;
import POO.modificadorFinal.model.Comprador;

public class CarroTeste {
    public static void main(String[] args) {
        Carro carro = new Carro();
        Comprador comprador = new Comprador("Gabriel", 20);

        //carro.COMPRADOR = comprador; ERROR


        System.out.println(carro.getCOMPRADOR().getNome());
        System.out.println(carro.getCOMPRADOR().getIdade());
        System.out.println("**************************");
        System.out.println(carro.getCOMPRADOR());
        System.out.println("**************************");
        System.out.println(comprador);
        System.out.println("**************************");
        comprador = carro.getCOMPRADOR();
        System.out.println(comprador);
        System.out.println("***************************");
        carro.getCOMPRADOR().setNome("Milena");
        carro.getCOMPRADOR().setIdade(21);
        System.out.println(carro.getCOMPRADOR());
    }
}
