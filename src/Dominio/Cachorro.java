package Dominio;

public class Cachorro {
    private String nome;
    private String raca;
    private int idade;

    // construtor
    public Cachorro(String nome, String raca, int idade) {
        this.nome = nome;
        this.raca = raca;
        this.idade = idade;
    }

    // Getter and Setter
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    //Métodos
    public void imprimirDados() {
        System.out.println("\nNome: " + nome + "\nRaça : " + raca + "\nidade: " + idade + "anos");
    }
}




