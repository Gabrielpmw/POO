package POO.excecao.main;

import POO.excecao.model.Leitor1;
import POO.excecao.model.Leitor2;

import java.io.*;

public class ExceptionTeste04 {
    public static void main(String[] args) {
        lerArquivo();
    }

    public static void lerArquivo(){
        try (Leitor1 leitor1 = new Leitor1(); Leitor2 leitor2 = new Leitor2() ){

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
