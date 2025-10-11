package Test;

import Classes.Gato;
import Classes.Cachorro;

public class CachorroTest {
    public static void main(String[] args) {
        Cachorro dog1 = new Cachorro("spike", "vira lata", 5);
        Cachorro dog2 = new Cachorro("Bolinha", "Pastor Alemão", 7);

        dog1.imprimirDados();
        dog2.imprimirDados();

        System.out.println();
        Gato cat1 = new Gato("Miau", 6, "vira lata");
        cat1.exibirDados();
    }
}


