
package testes.Medico;

import modelo.Medico;
import persistencia.MedicoDAO;

public class TestaMedicoGrava {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws Exception {
        
         Medico medico = new Medico();
        
        medico.setMatricula(303030);
        medico.setNome("Bia");
        medico.setIdade(31);
        medico.setEndereco("Morumbi");
        medico.setCpf("98751234678");
        medico.setSalario(1000);
        
        System.out.println(MedicoDAO.grava(medico));
    }
    
}
