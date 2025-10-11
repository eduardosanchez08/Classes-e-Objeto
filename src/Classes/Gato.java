package Classes;

public class Gato {
    private String nome;
    private int idade;
    private String raca;

    public Gato(String nome, int idade, String raca) {
        this.nome = nome;
        this.idade = idade;
        this.raca = raca;
    }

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

    public void  exibirDados(){
        System.out.println("nome: "+nome);
        System.out.println("idade: "+idade +" anos");
        System.out.println("raça: "+raca);
    }
}