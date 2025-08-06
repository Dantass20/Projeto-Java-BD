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
public class Exame {
    private String tipo;
    private String data;
    private double valor;
    private PlanoDeSaude planodesaude;
    private Medicamento medicamento;

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public PlanoDeSaude getPlanodesaude() {
        return planodesaude;
    }

    public void setPlanodesaude(PlanoDeSaude planodesaude) {
        this.planodesaude = planodesaude;
    }

    public Medicamento getMedicamento() {
        return medicamento;
    }

    public void setMedicamento(Medicamento medicamento) {
        this.medicamento = medicamento;
    }
    
    public Exame(){}
    
    public Exame(String tipo, String data, double valor, PlanoDeSaude planodesaude,
            Medicamento medicamento){
        this.tipo = tipo;
        this.data = data;
        this.valor = valor;
        this.planodesaude = planodesaude;
        this.medicamento = medicamento;
    }
    
    public String toString(){
        return"\n DADOS DO EXAME:" +
                "\n Tipo:" + getTipo()+
                "\n Data:" + getData()+
                "\n Valor:" + getValor()+
                "\n Plano de Saude:" + getPlanodesaude()+
                "\n Medicamento:" + getMedicamento();
    }

    public void setPaciente(Paciente leUm) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    public Object getPaciente() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
}
