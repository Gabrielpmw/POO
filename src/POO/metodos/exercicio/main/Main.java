package POO.metodos.exercicio.main;

import POO.metodos.exercicio.model.Funcionario;

public class Main {
    public static void main(String[] args) {
        double[] salario1 = {1560.21, 1783.8, 4322.50};
        double[] salario2 = {5234.6, 4583.84, 5342.60};
        double[] salario3 = {1234.32, 3456.23, 7355.23};

        Funcionario funcionario1 = new Funcionario("Gabriel", 20, salario1);
        Funcionario funcionario2 = new Funcionario("Milena", 21, salario2);
        Funcionario funcionario3 = new Funcionario("Ricardo", 22, salario3);

        funcionario1.imprimir();
        funcionario2.imprimir();
        funcionario3.imprimir();
    }
}
