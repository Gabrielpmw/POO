package POO.estatico.main;

import POO.estatico.model.Carro;

public class Main {
    public static void main(String[] args) {
        Carro carro1 = new Carro("Mustang", 200);
        Carro carro2 = new Carro("Fusca", 130);

        System.out.println(carro1);
        System.out.println("*******************");
        System.out.println(carro2);
    }
}
