package POO.metodos.exercicio.model;

public class Funcionario {
    private String nome;
    private int idade;
    private double[] salarios = new double[3];

    public Funcionario(String nome, int idade, double[] salarios) {
        this.nome = nome;
        this.idade = idade;
        this.salarios = salarios;
    }

    public double mediaSalarial(double[] salarios){
        double soma = 0;
        int tamanho = salarios.length;
        for (double salario : salarios){
            soma += salario;
        }

        return soma / tamanho;
    }

    public void imprimir(){
        System.out.println("=============================");
        System.out.println("Nome: " + this.nome);
        System.out.println("Idade: " + this.idade);
        System.out.println("Salários: ");
        for (double salario : salarios){
            System.out.print("R$" + String.format("%.2f", salario) + " ");
        }
        double media = mediaSalarial(this.salarios);
        System.out.println("Média de salário: " + String.format("%.2f", media));
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public double[] getSalario() {
        return salarios;
    }

    public void setSalario(double[] salario) {
        this.salarios = salario;
    }
}
