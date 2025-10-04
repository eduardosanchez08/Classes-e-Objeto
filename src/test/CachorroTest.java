package test;

import treino.Cachorro;

public class CachorroTest {
    public static void main(String[] args) {
        Cachorro cachorro = new Cachorro();
        cachorro.setNome("spike");
        cachorro.setraca("golden retriever");
        cachorro.setidade(7);

        cachorro.mostrarDados();

    }
}


