package test;

import treino.Carro;

public class CarroTest {
    public static void main(String[] args) {
        Carro carro = new Carro();

        carro.setmarca("Volkswagen");
        carro.setnome("Jetta tsi");
        carro.setmodelo("Sedan");
        carro.setcor("Branco");
        carro.setano(2017 / 18);

        carro.tabela();
        carro.acelerar();
        carro.limite();

    }
}
