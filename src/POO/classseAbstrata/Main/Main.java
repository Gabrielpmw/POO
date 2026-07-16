package POO.classseAbstrata.Main;

import POO.classseAbstrata.Model.Aluno;
import POO.classseAbstrata.Model.Professor;

public class Main {
    public static void main(String[] args) {
        Aluno aluno = new Aluno("Gabriel", 20, 'M', "vieiraribeiro@unitni.br", "Sistemas de Informação - S.I", 459821);
        Professor professor = new Professor("Milena", 21, 'F', "almeidavieira@unitins.br", "Sistemas de informação - S.I", "Doutora");

        System.out.println(aluno);
        System.out.println("**************");
        aluno.identificacao();
        System.out.println("**************");
        System.out.println(professor);
        System.out.println("**************");
        professor.identificacao();
    }
}
