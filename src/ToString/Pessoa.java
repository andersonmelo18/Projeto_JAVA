package ToString;

public class Pessoa {

    private String nome;
    private int idade;
    private double altura;

    public Pessoa() {
    }

    @Override
    public String toString() {
        return "Pessoa{" +
                "nome='" + nome + '\'' +
                ", idade=" + idade +
                ", altura=" + altura +
                '}';
    }

    public void setIdade (int idade) {
        this.idade = idade;
    }

    public int getIdade(){
        return this.idade;
    }

    public void setNome (String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public double getAltura(){
        return altura;
    }
}