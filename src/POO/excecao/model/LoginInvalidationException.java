package POO.excecao.model;

public class LoginInvalidationException extends Exception{

    public LoginInvalidationException(){
        super("login inválido");
    }

    public LoginInvalidationException(String message){
        super(message);
    }
}
