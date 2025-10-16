package ToString;

public class Aluno extends Pessoa {

    private String matricula;

    public Aluno(String matricula) {
        this.matricula = matricula;
    }

    public String getMatricula() {
        return matricula;
    }

    public String toString() {
        return super.toString() + ", Matrícula: " + matricula;
    }

}