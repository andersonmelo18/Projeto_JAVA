package ToString;

public class Disciplina {
    private String nome;
    private Aluno aluno;
    private Professor professor;

    public Disciplina(String nome) {
        this.nome = nome;
    }


    public void cadastrarAluno(Aluno aluno) {

        this.aluno = aluno;

    }

    public void ministrarDisciplina(Professor professor) {

        this.professor = professor;

    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return "Disciplina{" +
                "nome='" + nome + '\'' +
                ", aluno=" + aluno +
                ", professor=" + professor +
                '}';
    }

    public Aluno getAluno() {
        return aluno;
    }

    public Professor getProfessor() {
        return professor;
    }
}