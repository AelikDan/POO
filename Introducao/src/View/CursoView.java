package View;

import java.util.Scanner;

import Controller.CursoController;
import model.Aluno;
import model.Professor;

public class CursoView {
    //Atributo
    Professor jp = new Professor("João Pererira", "123.456", 0, 50, "12/02/1976");

    CursoController cursoJava = new CursoController("Programação Orientada a Objetos", jp);

    //Métodos view (Tela interativa CLI)
    int operacao;
    boolean continuar = true;
    Scanner sc = new Scanner(System.in);

    public void menu(){
        while(continuar){
            System.out.println("==Gerenciamento de Curso==");
            System.out.println("1. Cadastrar aluno");
            System.out.println("2. Informação do Curso");
            System.out.println("3. Lançar nota dos alunos");
            System.out.println("4. Status da Turma");
            System.out.println("5. Sair");
            System.out.println("==Escolha a Opção Desejada==");
            operacao = sc.nextInt();
            switch (operacao) {
                case 1:
                    Aluno aluno = cadastrarAluno();
                    cursoJava.adicionarAluno(aluno);
                    break;
                
                case 2:
                    cursoJava.infoCurso();
                    break;

                case 3:
                    cursoJava.notaAluno();
                    break;

                case 4:

                    break;

                case 5:
                    System.out.println("Saindo...");
                    break;
                
                default:
                    System.out.println("Informe uma opção válida!");
                    break;
            }
        }
    }

    private Aluno cadastrarAluno() {
        sc.nextLine();
        System.out.println("Digite o nome do aluno");
        String nome = sc.nextLine();
        System.out.println("Informe o cpf do aluno");
        String  cpf = sc.next();
        System.out.println("Informe a data de nascimento do aluno");
        String dataNasc = sc.next();
        System.out.println("Informe a matricula do aluno: ");
        String matricula = sc.next();
        System.out.println("Informe a idade do aluno");
        int idade = sc.nextInt();
        return new Aluno(nome, cpf, dataNasc, matricula, idade);
    }
}
