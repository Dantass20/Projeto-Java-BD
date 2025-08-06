/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package testes.Medico;

import persistencia.MedicoDAO;

/**
 *
 * @author user
 */
public class TestaMedicoAltera {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws Exception {
        
        System.out.println(MedicoDAO.altera("Matheus", 101010, 26, 5000, "25687169857", "Recanto da Emas"));
    }
    
}
