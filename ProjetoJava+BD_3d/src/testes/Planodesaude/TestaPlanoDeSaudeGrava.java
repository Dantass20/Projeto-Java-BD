/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package testes.Planodesaude;

import modelo.Atendente;
import modelo.PlanoDeSaude;
import persistencia.PlanoDeSaudeDAO;



/**
 *
 * @author user
 */
public class TestaPlanoDeSaudeGrava {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws Exception {
        
        PlanoDeSaude planodesaude = new PlanoDeSaude();
        planodesaude.setNome("Star Saúde");
        planodesaude.setValor(1500);
        
        Atendente atendente = new Atendente();
        atendente.setMatricula(101010);
        atendente.setSalario(5000);
        
        planodesaude.setAtendente(atendente);
        
        System.out.println(PlanoDeSaudeDAO.grava(planodesaude));
    }
    
}
