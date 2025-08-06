/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package testes.Planodesaude;

import persistencia.PlanoDeSaudeDAO;

/**
 *
 * @author user
 */
public class TestaPlanoDeSaudeExclui {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws Exception {
        
        System.out.println(PlanoDeSaudeDAO.exclui(101010));
    }
    
}
