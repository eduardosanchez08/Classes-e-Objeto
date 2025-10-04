package treino;

public class Carro {
    public String marca;
    public String nome;
    public String modelo;
    public String cor;
    public int ano;

    public void tabela() {
        System.out.println("\nmarca: " + marca + "\nnome: " + nome + "\nmodelo: " + modelo + "\ncor: " + cor + "\nano: " + ano);
    }


    public void acelerar() {
        System.out.println("\n" + nome + " está acelerando em:'120km'");
    }

    public void limite() {
        System.out.println("Atingiu o limite de velocidade!!");
    }
}