/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package testes.atendente;

import persistencia.AtendenteDAO;

/**
 *
 * @author user
 */
public class TestaAtendenteAltera {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws Exception {
        // TODO code application logic here
        
        System.out.println(AtendenteDAO.altera("Matheus", 404040, 26, 5000, "25687169857", "Recanto da Emas"));
        
       
    }
    
}
