/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package persistencia;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import modelo.Medicamento;

/**
 *
 * @author user
 */
public class MedicamentoDAO {
    
    protected static Connection connection;

protected static PreparedStatement st;

protected static ResultSet rs;

public static List<Medicamento> leTodos() throws Exception{

List<Medicamento> listMedicamentos = new ArrayList<Medicamento>();

try {

String sql = "SELECT * FROM MEDICAMENTO";

connection = GerenteDeConexao.getConnection();

st = connection.prepareStatement(sql);

rs = st.executeQuery();

while (rs.next()) {

Medicamento a = new Medicamento();

a.setNome(rs.getString("nome"));

a.setDose(rs.getString("dose"));

a.setValor(rs.getDouble("valor"));

a.setMedico(MedicoDAO.leUm((int) rs.getDouble("medico_salario")));

listMedicamentos.add(a);

}

st.close();

} catch (Exception e) {

System.out.println(e.getMessage());

}

return listMedicamentos;

}

public static Medicamento leUm(int medico_salario) throws Exception {

Medicamento medicamento = new Medicamento();

 try {

String sql = "SELECT * FROM Medicamento WHERE medico_salario = ?";

connection = GerenteDeConexao.getConnection();

st = connection.prepareStatement(sql);

st.setInt(1, medico_salario);

rs = st.executeQuery();

if (rs.next()) {

medicamento.setNome(rs.getString("nome"));

medicamento.setDose(rs.getString("dose"));

medicamento.setValor(rs.getDouble("valor"));

medicamento.setMedico(MedicoDAO.leUm((int) rs.getDouble("medico_salario")));


}

st.close();

} catch (SQLException e) {

System.out.println(e.getMessage());

}

return medicamento;

}

public static int grava(Medicamento medicamento) throws Exception {

int ret = 0;

try {

String sql = "INSERT INTO Medicamento (nome,dose,valor,medico_salario,) VALUES (?, ?, ?, ?)";

connection = GerenteDeConexao.getConnection();

st = connection.prepareStatement(sql);

st.setString(1, medicamento.getNome());

st.setString(2, medicamento.getDose());

st.setDouble(3, medicamento.getValor());

st.setDouble(4, medicamento.getMedico().getSalario());

ret = st.executeUpdate();

 st.close();

} catch (SQLException e) {

System.out.println(e.getMessage());

}

return ret;

}

public static int altera(Medicamento medicamento) throws Exception {

int ret = 0;

try {

String sql = "UPDATE medicamento SET nome = ?, dose = ?, valor = ?, salario = ?  WHERE matricula = ?";

connection = GerenteDeConexao.getConnection();

st = connection.prepareStatement(sql);

st.setString(1, medicamento.getNome());

st.setString(2, medicamento.getDose());

st.setDouble(3,medicamento.getValor());

st.setDouble(4, medicamento.getMedico().getSalario());

st.setInt(5, medicamento.getMedico().getMatricula());

ret = st.executeUpdate();

st.close();

} catch (SQLException e) {

System.out.println(e.getMessage());

}

return ret;

}

public static int exclui(int medico_salario) throws Exception {

int ret = 0;

try {

String sql = "DELETE FROM medicamento WHERE medico_salario = ?";

connection = GerenteDeConexao.getConnection();

st = connection.prepareStatement(sql);

st.setInt(1, medico_salario);

ret = st.executeUpdate();

st.close();

} catch (SQLException e) {

System.out.println(e.getMessage());

}

return ret;

}
}
