package treino;

public class Cachorro {

    public String nome;
    public String raca;
    public int idade;


    public void latir() {
        System.out.println(nome + "está latindo: AU AU");
    }

    public void mostrarDados() {
        System.out.println("\nnome: " + nome + "\nraça: " + raca + "\nidade: " + idade);
    }
}


