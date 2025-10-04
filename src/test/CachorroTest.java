package test;

import treino.Cachorro;

public class CachorroTest {
    public static void main(String[] args) {
        Cachorro cachorro = new Cachorro();

        cachorro.nome = "spike";
        cachorro.raca = "golden retriever";
        cachorro.idade = 7;

        cachorro.latir();
        cachorro.mostrarDados();

    }
}


