package Classes;

public class Animal {
    String nome;
    int idade;

    public void emitirSom() {
        System.out.println("som de animal");
    }

    public void alimentar() {
        System.out.println(getNome()+ " Esta se alimentado");
    }

    public void exibirDados() {
        System.out.println();
        System.out.println();
    }


    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }
}
