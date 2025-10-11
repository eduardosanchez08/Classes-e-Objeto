package Test;

import Classes.Gato;
import Classes.Cachorro;

public class Main {
    public static void main(String[] args) {
        Cachorro dog1 = new Cachorro();
        dog1.setIdade(5);
        dog1.setNome("Eduardo");
        dog1.exibirDados();
        dog1.alimentar();
        dog1.emitirSom();

    }
}