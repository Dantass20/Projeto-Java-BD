/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package testes.Exame;

import persistencia.ExameDAO;

/**
 *
 * @author user
 */
public class TesteExameLeTodos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws Exception {
        
        System.out.println(ExameDAO.leTodos());
    }
    
}
