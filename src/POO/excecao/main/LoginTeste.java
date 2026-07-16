package POO.excecao.main;

import POO.excecao.model.LoginInvalidationException;

import java.util.Scanner;

public class LoginTeste {
    public static void main(String[] args) {
        try {
            logar();
        }catch (LoginInvalidationException e){
            e.printStackTrace();
        }
    }

    public static void logar() throws LoginInvalidationException {
        Scanner scanner = new Scanner(System.in);

        String username = "Gabriel";
        String senha = "123456";

        System.out.println("username: ");
        String usernameDB = scanner.nextLine();

        System.out.println("senha: ");
        String senhaDB = scanner.nextLine();

        if (!usernameDB.equals(username) || !senhaDB.equals(senha)){
            throw new LoginInvalidationException();
        }

        System.out.println("Usuario logado");
    }
}
