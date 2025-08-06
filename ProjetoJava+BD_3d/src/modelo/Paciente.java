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
public class Paciente extends Pessoa {
    private int matricula;
    private Exame exame;

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public Exame getExame() {
        return exame;
    }

    public void setExame(Exame exame) {
        this.exame = exame;
    }
    
    public Paciente(){}
    
    public Paciente(int matricula, Exame exame, String nome, 
            int idade, String cpf, String endereco){
        super(nome, idade, cpf, endereco);
        this.matricula = matricula;
        this.exame = exame;
    }
    
    public String toString(){
        return"\n DADOS DO PACIENTE:" +
                "\n Nome:" + getNome()+
                "\n Idade:" + getIdade()+
                "\n Cpf:" + getCpf()+
                "\n Endereço:" + getEndereco()+
                "\n Matricula:" + getMatricula()+
                "\n Exame:" + getExame();
    }
    
}
