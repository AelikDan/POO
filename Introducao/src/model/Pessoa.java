package model;

public class Pessoa {
    //atributos
    String cpf;
    String nome;
    String dataNasc;
    int idade;

    //métodos

    //Getter and Setters
    public void setCpf(String nome){
        this.nome = nome;
    }

    public String getNome(){
        return this.nome;
    }

    public void setIdade(int idade){
        this.idade = idade;
    }

    public int getIdade(){
        return this.idade;
    }

    public void dataNasc(String dataNasc){
        this.dataNasc = dataNasc;
    }

    public String getdataNasc(){
        return this.dataNasc;
    }

    //construtor
    public Pessoa(String cpf, String nome, int idade, String dataNasc){
        this.cpf = cpf;
        this.nome = nome;
        this.idade = idade;
        this.dataNasc = dataNasc;
    }

    //exibir informações
    public void exibirInfo(){
        System.out.println("Nome: "+nome);
        System.out.println("CPF: "+cpf);
        System.out.println("Idade: "+idade);
        System.out.println("Data de nascimento: "+dataNasc);
    }
}


