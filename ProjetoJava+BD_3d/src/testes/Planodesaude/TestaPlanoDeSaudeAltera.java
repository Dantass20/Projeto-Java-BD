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
public class TestaPlanoDeSaudeAltera {

    
    public static void main(String[] args) throws Exception {
        
        PlanoDeSaude planodesaude = new PlanoDeSaude();
        planodesaude.setNome("Saude Mais");
        planodesaude.setValor(1200);
        
        Atendente atendente = new Atendente();
        atendente.setMatricula(101010);
        atendente.setSalario(5500);
        
        planodesaude.setAtendente(atendente);
        
        System.out.println(PlanoDeSaudeDAO.altera(planodesaude));
    }
    
}
