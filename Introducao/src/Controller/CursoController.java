package Controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import model.Aluno;
import model.Professor;

public class CursoController {
    //Classe que vai realizar a interação entre os modelos 
    //E a interface view
    //Atributos
    private String nomeCurso;
    private Professor professor; //Instanciar um obj da classe professor
    private List<Aluno> alunosList;

    //Metodos
    //ctor
    public CursoController(String nome, Professor professor) {
        this.nomeCurso = nomeCurso;
        this.professor = professor;
        this.alunosList = new ArrayList<>(); //Vetor de objetos Alunos
    }

    //crud
    //Adicionar um aluno
    public void adicionarAluno(Aluno aluno){
        alunosList.add(aluno);
    }

    //exibir curso(read)
    public void infoCurso(){
        System.out.println("Nome do curso: "+nomeCurso);
        System.out.println("Professor: "+professor.getNome());
        System.out.println("========================");
        //Imprimir a lista de alunos
        for (Aluno aluno : alunosList) {
            System.out.println(aluno.getNome());
        }
        System.out.println("========================");
    }

    public void notaAluno(){
        //Colocar o Scanner aqui
        Scanner sc = new Scanner(System.in);
        for (Aluno aluno : alunosList) {
            System.out.println("Informe a nota do aluno "+aluno.getNome());
            aluno.setNota(sc.nextDouble());
            
        }
    }
}
