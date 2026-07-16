package excecao.main;

import excecao.model.Funcionario;
import excecao.model.LoginInvalidationException;
import excecao.model.Pessoa;

import java.io.FileNotFoundException;

public class Sobrescrita {
    public static void main(String[] args) {
        Pessoa funcionario = new Funcionario();
        try {
            funcionario.salvar();

        }catch (FileNotFoundException e){
            e.printStackTrace();
        }catch (LoginInvalidationException e){
            e.printStackTrace();
        }
    }
}
