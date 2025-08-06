/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modelo;

/**
 *
 * @author 370770
 */
public class Medico extends Pessoa {
    private double salario;
    private int matricula;

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }
    
    public Medico(){}
    
    public Medico(double salario, int matricula, String nome, int idade, 
            String cpf, String endereco){
        super(nome, idade, cpf, endereco);
        this.salario = salario;
        this.matricula = matricula;
    }
    
    public String toString(){
        return"\n DADOS DO MÉDICO:" +
                "\n Nome:" + getNome()+
                "\n Idade:" + getIdade()+
                "\n Cpf:" + getCpf()+
                "\n Endereço:" + getEndereco()+
                "\n Matricula:" + getMatricula()+
                "\n Salário:" + getSalario();
    }
}
