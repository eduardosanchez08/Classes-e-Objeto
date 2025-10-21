package Classes;

public class Cachorro extends Animal {
    private String nome, raca;
    private int idade;

    public Cachorro(String nome, String raca, int idade) {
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
        System.out.println("raça: " + this.raca);
        System.out.println(this.idade + " anos");
        System.out.println(getNome() + " Está latindo: Au Au Au Au Au Au!");
        System.out.println(getNome() + " Foi comer ração, ele gosotu muito");
    }
}
