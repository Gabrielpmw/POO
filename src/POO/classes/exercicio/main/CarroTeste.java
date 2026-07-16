package POO.classes.exercicio.main;

import POO.classes.exercicio.model.Carro;

import java.util.List;

public class CarroTeste {
    public static void main(String[] args) {
        Carro carro1 = new Carro("Fusca bala", "Sport", 1969);
        Carro carro2 = new Carro("Brasilia", "Comfort", 1994);
        Carro carro3 = new Carro("Astra", "Sport", 2026);

        List<Carro> carros = List.of(carro1, carro2, carro3);

        for (Carro carro : carros){
            imprimir(carro);
        }
    }

    public static void imprimir(Carro carro){
        System.out.println("Nome: " + carro.getNome());
        System.out.println("Modelo: " + carro.getModelo());
        System.out.println("Ano: " + carro.getAno());
        System.out.println("******************************");
    }
}
