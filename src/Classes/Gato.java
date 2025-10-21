package Classes;

public class Gato extends Animal {
    private String nome, raca;
    private int idade;

    public Gato(String nome, String raca, int idade) {
        this.nome = nome;
        this.raca = raca;
        this.idade = idade;
    }

    @Override
    public String getNome() {
        return nome;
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

    @Override
    public void emitirSom() {
    }

    @Override
    public void comer() {
    }

    public void mostrarDados() {
        System.out.println(this.nome);
        System.out.println("Raça: " + this.raca);
        System.out.println(this.idade + " anos");
        System.out.println(getNome() + " Está miando: Miau Miau Miau Miau!");
        System.out.println(getNome() + " Foi comer uma sardinha, ela não gostou");

    }
}