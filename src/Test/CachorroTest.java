package Test;

import Dominio.Cachorro;

public class CachorroTest {
    public static void main(String[] args) {
        Cachorro dog1 = new Cachorro("Spike", "vira lata", 5);
        Cachorro dog2 = new Cachorro("Bolinha", "Pastor Alemão", 7);

        dog1.imprimirDados();
        dog2.imprimirDados();
    }
}