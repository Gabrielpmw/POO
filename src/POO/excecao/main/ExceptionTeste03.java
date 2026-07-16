package POO.excecao.main;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class ExceptionTeste03 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Diga o nome do arquivo a ser criado: ");
        String palavra = scanner.nextLine();
        try {
            criarNovoArquivo(palavra);
        }catch (IOException | RuntimeException e){
            e.printStackTrace();
        }finally {
            scanner.close();
        }
    }

    public static void criarNovoArquivo(String arquivo)throws IOException{
        File file = new File("arquivos\\" + arquivo + ".txt");

        try {
            boolean isCriado = file.createNewFile();
            System.out.println("Arquivo criado: " + isCriado);
        }catch (IOException e){
            e.printStackTrace();

            throw e;
        }
    }
}
