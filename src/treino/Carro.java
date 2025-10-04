package treino;

public class Carro {
    private String marca;
    private String nome;
    private String modelo;
    private String cor;
    private int ano;

    public void setmarca(String marca) {
        this.marca = marca;
    }

    public String getmarca() {
        return marca;
    }

    public void setnome(String nome) {
        this.nome = nome;
    }

    public String getnome() {
        return nome;
    }

    public void setmodelo(String modelo) {
        this.modelo = modelo;
    }

    public String getmodelo() {
        return modelo;
    }

    public void setcor(String cor) {
        this.cor = cor;
    }

    public String getcor() {
        return cor;
    }

    public void setano(int ano) {
        this.ano = ano;
    }

    public int getano() {
        return ano;
    }


    public void tabela() {
        System.out.println("\nmarca: " + marca + "\nnome: " + nome + "\nmodelo: " + modelo + "\ncor: " + cor + "\nano:" + ano);
    }

    public void acelerar() {
        System.out.println("\n" + nome + " está acelerando em:'120km'");
    }

    public void limite() {
        System.out.println("Atingiu o limite de velocidade!!");
    }
}