package Classes;

public class Cachorro extends Animal {
    private String raca;

    @Override
    public void  emitirSom() {
        super.emitirSom();
        System.out.println(nome + "Está latindo: Au au au au au au");
    }

    @Override
    public void alimentar() {
        super.alimentar();
        System.out.println(super.getNome()+ " gostou muito au au au");
    }
    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("nome do animal: "+ super.getNome() +"\nEssa é a idade do cachorro: "+super.getIdade());
    }


    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }
}