package Colecoes.map.main;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Map<String, String> map = new LinkedHashMap<>();
        map.put("teklado", "teclado");
        map.put("mouze", "mouse");
        map.put("vc", "você");
        map.put("vc", "você2");

        System.out.println(map);

        System.out.println("_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-");

        for (String key : map.keySet()){
            System.out.println(key + ": " + map.get(key) );
        }

        System.out.println("_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-");

        for (String value : map.values()){
            System.out.println(value);
        }

        System.out.println("_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-");

        for (Map.Entry<String, String> entry : map.entrySet()){
            System.out.println("Chave: " + entry.getKey());
            System.out.println("Valor: " + entry.getValue());
        }
    }
}
