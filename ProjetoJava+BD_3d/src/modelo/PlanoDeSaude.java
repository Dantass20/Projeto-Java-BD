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
public class PlanoDeSaude {
    private String nome;
    private double valor;
    private Atendente atendente;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public Atendente getAtendente() {
        return atendente;
    }

    public void setAtendente(Atendente atendente) {
        this.atendente = atendente;
    }
    
    public PlanoDeSaude(){}
    
    public PlanoDeSaude(String nome, double valor, Atendente atendente){
        this.nome = nome;
        this.valor = valor;
        this.atendente = atendente;
    }
    
    public String toString(){
        return"\n DADOS DO PLANO DE SAÚDE:" +
                "\n Nome:" + getNome()+
                "\n Valor:" + getValor()+
                "\n Dados do Atendente:" + getAtendente();
    }

    public void setValor(int i) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
}
