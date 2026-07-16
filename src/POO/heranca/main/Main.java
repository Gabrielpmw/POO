package POO.heranca.main;

import POO.heranca.model.Aluno;
import POO.heranca.model.Pessoa;
import POO.heranca.model.Professor;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        Aluno aluno1 = new Aluno("Gabriel", 20, "Sitemas de informação");
        Aluno aluno2 = new Aluno("Milena", 20, "ADS");
        Aluno aluno3 = new Aluno("Ricardo", 21, "Ciência da compuação");

        Professor professor1 = new Professor("Wiltom Pereira", 45, "React");
        Professor professor2 = new Professor("Carlos", 30, "Sistemas distribuídos");
        Professor professor3 = new Professor("Alex", 90, "Java");

        List<Pessoa> pessoas = List.of(aluno1, aluno2, aluno3, professor1, professor2, professor3);

        for (Pessoa pessoa : pessoas){
            if (pessoa instanceof Aluno){
                Aluno aluno = (Aluno) pessoa;
                System.out.println(aluno);
            }else {
                Professor professor = (Professor) pessoa;
                System.out.println(professor);
            }
        }
   }

}
