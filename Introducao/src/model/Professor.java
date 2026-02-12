//Subclasse de pessoa
package model;

public class Professor extends Pessoa {
    //Atributos
    private double salario;

    public Professor(String nome, String cpf, double salario, int idade, String dataNasc){
        super(cpf, nome, idade, dataNasc);
        this.salario = salario;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    @Override
    public void exibirInfo(){
        super.exibirInfo();
        System.out.println("Salario: R$"+salario);
    } 
}
