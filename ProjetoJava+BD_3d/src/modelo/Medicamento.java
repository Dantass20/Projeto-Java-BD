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
public class Medicamento {
    private String nome;
    private String dose;
    private double valor;
    private Medico medico;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDose() {
        return dose;
    }

    public void setDose(String dose) {
        this.dose = dose;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public Medico getMedico() {
        return medico;
    }

    public void setMedico(Medico medico) {
        this.medico = medico;
    }
    
    public Medicamento(){}
    
    public Medicamento(String nome, String dose, 
            double valor, Medico medico){
        this.nome = nome;
        this.dose = dose;
        this.valor = valor;
        this.medico = medico;
    }
    
    public String toString(){
        return"\n DADOS DO MEDICAMENTO:" +
                "\n Nome:" + getNome()+
                "\n Dose:" + getDose()+
                "\n Valor:" + getValor()+
                "\n Medico:" + getMedico();
    }

    public void setIdade(String string) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    public void setMatricula(String string) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
}
