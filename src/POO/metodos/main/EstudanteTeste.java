package POO.metodos.main;

import POO.metodos.model.Estudante;

public class EstudanteTeste {
    public static void main(String[] args) {
        Estudante estudante = new Estudante("Milena", 20);
        MudarEstudante mudar = new MudarEstudante();

//        System.out.println(estudante);
//        mudar.mudar(estudante);
//        System.out.println(estudante);

        estudante.imprimi();
    }

}
