package org.example;

import Classes.*;

public class Main {
    public static void main(String[] args) {
        Animal[] animais = new Animal[2];

        Pessoa p = new Pessoa("Eduardo");
        Cachorro c1 = new Cachorro("spike", "Pastor Alemão", 5);
        p.adotarCachorro(c1);
        c1.emitirSom();
        c1.comer();

        Gato g1 = new Gato("lilica", "Persa", 7);
        p.adotarGato(g1);
        g1.emitirSom();
        g1.comer();

        p.mostrarCachorros();
        p.mostrarGato();
    }
}