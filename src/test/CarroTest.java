package test;

import treino.Carro;

public class CarroTest {
    public static void main(String[] args) {
        Carro carro = new Carro();

        carro.marca = "Volkswagen";
        carro.nome = "Jetta tsi";
        carro.modelo = "Sedan";
        carro.cor = "Branco";
        carro.ano = 2017 / 18;

        carro.tabela();
        carro.acelerar();
        carro.limite();

    }
}
