package Classes;

import java.util.ArrayList;
import java.util.List;

public class Pessoa {
    String nome;
    List<Cachorro> cachorros = new ArrayList<>();
    List<Gato> gato = new ArrayList<>();

    public Pessoa(String nome) {
        this.nome = nome;
    }

    public void adotarCachorro(Cachorro c) {
        this.cachorros.add(c);
        System.out.println(this.nome + " adotou " + c.getNome());
    }

    public void adotarGato(Gato g) {
        this.gato.add(g);
        System.out.println(this.nome + " adotou " + g.getNome());
    }

    public void mostrarCachorros() {
        System.out.println("\n" + this.nome + " tem os seguintes cachorros:");
        for (Cachorro c : cachorros) {
            c.mostrarDados();
        }
    }

    public void mostrarGato() {
        System.out.println("\n" + this.nome + " tem os seguintes gatos:");
        for (Gato g : gato) {
            g.mostrarDados();
        }
    }
}

