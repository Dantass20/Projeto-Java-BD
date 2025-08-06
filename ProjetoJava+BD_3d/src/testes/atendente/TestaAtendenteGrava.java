/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package testes.atendente;

import modelo.Atendente;
import persistencia.AtendenteDAO;

/**
 *
 * @author user
 */
public class TestaAtendenteGrava {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws Exception {
        // TODO code application logic here
        
        Atendente atendente = new Atendente();
        
        atendente.setMatricula(505050);
        atendente.setNome("Jubileu");
        atendente.setIdade(29);
        atendente.setEndereco("ruazinha");
        atendente.setCpf("58978545623");
        atendente.setSalario(3500);
        
        System.out.println(AtendenteDAO.grava(atendente));
    }
    
}
