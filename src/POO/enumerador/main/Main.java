package POO.enumerador.main;

import POO.enumerador.model.Cliente;
import POO.enumerador.model.TipoPessoa;

public class Main {
    public static void main(String[] args) {
        Cliente cliente1 = new Cliente("Gabriel", TipoPessoa.valueOf(1));
        Cliente cliente2 = new Cliente("Milena", TipoPessoa.valueOf(2));

        System.out.println(cliente1);
        System.out.println("***************");
        System.out.println(cliente2);

        System.out.println("Desconto para cada tipo de cliente: ");
        System.out.println("Porcentagem em desconto para o cliente " + cliente1.getNome() + ": " + cliente1.getTipo().desconto());
        System.out.println("Porcentagem em desconto para o cliente " + cliente2.getNome() + ": " + cliente2.getTipo().desconto());
    }
}
