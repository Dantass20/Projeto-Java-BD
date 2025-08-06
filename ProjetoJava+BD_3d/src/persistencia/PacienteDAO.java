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
import modelo.Paciente;

public class PacienteDAO {
    
    protected static Connection connection;

protected static PreparedStatement st;

protected static ResultSet rs;

public static List<Paciente> leTodos() throws Exception{

List<Paciente> listPacientes = new ArrayList<Paciente>();

try {

String sql = "SELECT * FROM PACIENTE";

connection = GerenteDeConexao.getConnection();

st = connection.prepareStatement(sql);

rs = st.executeQuery();

while (rs.next()) {

Paciente a = new Paciente();

a.setMatricula(rs.getInt("matricula"));

a.setNome(rs.getString("nome"));

a.setIdade(rs.getInt("idade"));

a.setEndereco(rs.getString("endereco"));

a.setCpf(rs.getString("cpf"));

a.setCpf(rs.getString("Exame"));

listPacientes.add(a);

}

st.close();

} catch (Exception e) {

System.out.println(e.getMessage());

}

return listPacientes;

}

public static Paciente leUm(int matricula) throws Exception {

Paciente paciente = new Paciente();

 try {

String sql = "SELECT * FROM Paciente WHERE matricula = ?";

connection = GerenteDeConexao.getConnection();

st = connection.prepareStatement(sql);

st.setInt(1, matricula);

rs = st.executeQuery();

if (rs.next()) {

paciente.setMatricula(rs.getInt("matricula"));

paciente.setNome(rs.getString("nome"));

paciente.setIdade(rs.getInt("idade"));

paciente.setEndereco(rs.getString("endereco"));

paciente.setCpf(rs.getString("cpf"));

paciente.setCpf(rs.getString("exame"));

}

st.close();

} catch (SQLException e) {

System.out.println(e.getMessage());

}

return paciente;

}

public static int grava(Paciente paciente) throws Exception {

int ret = 0;

try {

String sql = "INSERT INTO Paciente (matricula,nome,idade,endereco,cpf,exame_tipo,exame_data,"
        + "exame_valor,planodesaude_nome,planodesaude_valor,atendentematricula,atendentesalario,"
        + "medicamento_nome,medicamento_dose,medicamento_valor, medico_salario,medico_matricula) VALUES (?, ?, ?, ?, ? ,?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

connection = GerenteDeConexao.getConnection();

st = connection.prepareStatement(sql);

st.setInt(1, paciente.getMatricula());

st.setString(2, paciente.getNome());

st.setInt(3, paciente.getIdade());

st.setString(4, paciente.getEndereco());

st.setString(5, paciente.getCpf());

st.setString(6, paciente.getExame().getTipo());

st.setString(7, paciente.getExame().getData());

st.setDouble(8, paciente.getExame().getValor());

st.setString(9, paciente.getExame().getPlanodesaude().getNome());

st.setDouble(10, paciente.getExame().getPlanodesaude().getValor());

st.setInt(11, paciente.getExame().getPlanodesaude().getAtendente().getMatricula());

st.setDouble(12, paciente.getExame().getPlanodesaude().getAtendente().getSalario());

st.setString(13, paciente.getExame().getMedicamento().getNome());

st.setString(14, paciente.getExame().getMedicamento().getDose());

st.setDouble(15, paciente.getExame().getMedicamento().getValor());

st.setDouble(16, paciente.getExame().getMedicamento().getMedico().getSalario());

st.setInt(17, paciente.getExame().getMedicamento().getMedico().getMatricula());



ret = st.executeUpdate();

 st.close();

} catch (SQLException e) {

System.out.println(e.getMessage());

}

return ret;

}

public static int altera(Paciente paciente) throws Exception {

int ret = 0;

try {

String sql = "UPDATE paciente SET nome = ?, idade = ?, endereco = ?, cpf = ?, exame = ?  WHERE matricula = ?";

connection = GerenteDeConexao.getConnection();

st = connection.prepareStatement(sql);

st.setInt(1, paciente.getMatricula());

st.setString(2, paciente.getNome());

st.setInt(3, paciente.getIdade());

st.setString(4, paciente.getEndereco());

st.setString(5, paciente.getCpf());

st.setString(6, paciente.getExame().getTipo());

st.setString(7, paciente.getExame().getData());

st.setDouble(8, paciente.getExame().getValor());

st.setString(9, paciente.getExame().getPlanodesaude().getNome());

st.setDouble(10, paciente.getExame().getPlanodesaude().getValor());

st.setInt(11, paciente.getExame().getPlanodesaude().getAtendente().getMatricula());

st.setDouble(12, paciente.getExame().getPlanodesaude().getAtendente().getSalario());

st.setString(13, paciente.getExame().getMedicamento().getNome());

st.setString(14, paciente.getExame().getMedicamento().getDose());

st.setDouble(15, paciente.getExame().getMedicamento().getValor());

st.setDouble(16, paciente.getExame().getMedicamento().getMedico().getSalario());

st.setInt(17, paciente.getExame().getMedicamento().getMedico().getMatricula());

ret = st.executeUpdate();

st.close();

} catch (SQLException e) {

System.out.println(e.getMessage());

}

return ret;

}

public static int exclui(int matricula) throws Exception {

int ret = 0;

try {

String sql = "DELETE FROM paciente WHERE matricula = ?";

connection = GerenteDeConexao.getConnection();

st = connection.prepareStatement(sql);

st.setInt(1, matricula);

ret = st.executeUpdate();

st.close();

} catch (SQLException e) {

System.out.println(e.getMessage());

}

return ret;

}
}


