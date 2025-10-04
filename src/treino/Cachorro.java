package treino;

public class Cachorro {

    private String nome;
    private String raca;
    private int idade;

//    public Cachorro(String nome, String raca, int idade) {
//        this.nome = nome;
//        this.raca = raca;
//        this.idade = idade;
//    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getnome() {
        return nome;
    }

    public void setraca(String raca) {
        this.raca = raca;
    }

    public String getraca() {
        return raca;
    }

    public void setidade(int idade) {
        this.idade = idade;
    }

    public int getidade() {
        return idade;

    }

    public void mostrarDados() {
        System.out.println("\nnome: " + nome + "\nraça: " + raca + "\nidade: " + idade);
    }


}

