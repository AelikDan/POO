//Subclasse de pessoa
package model;

public class Aluno extends Pessoa{
    //ATRIBUTOS
    private String matricula;
    private double nota;

    //Metodos
    //Construtor
    public Aluno(String nome, String cpf, String dataNasc, String matricula, int idade){
        super(cpf, nome, idade, dataNasc);
        this.matricula = matricula;

    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }

    //Exibir informações do aluno
    @Override  //Polimorfismo de classe
    public void exibirInfo(){
        super.exibirInfo();
        System.out.println("Matricula: "+matricula);
    }

    
}
