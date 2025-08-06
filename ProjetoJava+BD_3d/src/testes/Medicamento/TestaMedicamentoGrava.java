/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package testes.Medicamento;

import modelo.Medicamento;
import modelo.Medico;
import persistencia.MedicamentoDAO;



/**
 *
 * @author user
 */
public class TestaMedicamentoGrava {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws Exception {
        
        Medicamento medicamento = new Medicamento();
        medicamento.setNome("Ibuprofeno");
        medicamento.setDose("500ml");
        medicamento.setValor(250);
        
        Medico medico = new Medico();
        medico.setSalario(2500);
        
        
        medicamento.setMedico(medico);
        
        System.out.println(MedicamentoDAO.grava(medicamento));
    }
    
}
