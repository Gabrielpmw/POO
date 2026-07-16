package POO.excecao.model;

import java.io.FileNotFoundException;

public class Funcionario extends Pessoa{

    @Override
    public void salvar() throws LoginInvalidationException, FileNotFoundException {
        System.out.println("Salvando funcionario");
    }
}
