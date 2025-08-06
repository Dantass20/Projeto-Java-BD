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
import modelo.PlanoDeSaude;



/**
 *
 * @author user
 */
public class PlanoDeSaudeDAO {
    
    protected static Connection connection;

protected static PreparedStatement st;

protected static ResultSet rs;

public static List<PlanoDeSaude> leTodos() throws Exception{

List<PlanoDeSaude> listPlanosDeSaude = new ArrayList<PlanoDeSaude>();

try {

String sql = "SELECT * FROM plano de saude";

connection = GerenteDeConexao.getConnection();

st = connection.prepareStatement(sql);

rs = st.executeQuery();

while (rs.next()) {

PlanoDeSaude a = new PlanoDeSaude();

a.setNome(rs.getString("nome"));

a.setValor(rs.getDouble("valor"));

a.setAtendente(AtendenteDAO.leUm(rs.getInt("Atendente_matricula")));

a.setAtendente(AtendenteDAO.leUm((int) rs.getDouble("Atendente_salario")));

listPlanosDeSaude.add(a);

}

st.close();

} catch (Exception e) {

System.out.println(e.getMessage());

}

return listPlanosDeSaude;

}

public static PlanoDeSaude leUm(int atendente_matricula) throws Exception {

PlanoDeSaude planodesaude = new PlanoDeSaude();

 try {

String sql = "SELECT * FROM plano de saude WHERE Atendente_matricula = ?";

connection = GerenteDeConexao.getConnection();

st = connection.prepareStatement(sql);

st.setInt(1, atendente_matricula);

rs = st.executeQuery();

if (rs.next()) {

planodesaude.setNome(rs.getString("nome"));

planodesaude.setValor(rs.getDouble("valor"));

planodesaude.setAtendente(AtendenteDAO.leUm(rs.getInt("Atendente_matricula")));

planodesaude.setAtendente(AtendenteDAO.leUm((int) rs.getDouble("Atendente_salario")));

}

st.close();

} catch (SQLException e) {

System.out.println(e.getMessage());

}

return planodesaude;

}

public static int grava(PlanoDeSaude planodesaude) throws Exception {

int ret = 0;

try {

String sql = "INSERT INTO plano de saude (nome,valor,Atendente_matricula,Atendente_salario) VALUES (?, ?, ?, ?)";

connection = GerenteDeConexao.getConnection();

st = connection.prepareStatement(sql);

st.setString(1, planodesaude.getNome());

st.setDouble(2, planodesaude.getValor());

st.setInt(3, planodesaude.getAtendente().getMatricula());

st.setDouble(4, planodesaude.getAtendente().getSalario());

ret = st.executeUpdate();

 st.close();

} catch (SQLException e) {

System.out.println(e.getMessage());

}

return ret;

}

public static int altera(PlanoDeSaude planodesaude) throws Exception {

int ret = 0;

try {

String sql = "UPDATE plano de saude SET nome = ?, valor = ?, Atendente_matricula = ?, Atendente_salario = ? WHERE matr = ?";

connection = GerenteDeConexao.getConnection();

st = connection.prepareStatement(sql);

st.setString(1, planodesaude.getNome());

st.setDouble(2,planodesaude.getValor());

st.setInt(3, planodesaude.getAtendente().getMatricula());

st.setDouble(4, planodesaude.getAtendente().getSalario());

ret = st.executeUpdate();

st.close();

} catch (SQLException e) {

System.out.println(e.getMessage());

}

return ret;

}

public static int exclui(int Atendente_matricula) throws Exception {

int ret = 0;

try {

String sql = "DELETE FROM plano de saude WHERE Atendente_matricula = ?";

connection = GerenteDeConexao.getConnection();

st = connection.prepareStatement(sql);

st.setInt(1, Atendente_matricula);

ret = st.executeUpdate();

st.close();

} catch (SQLException e) {

System.out.println(e.getMessage());

}

return ret;

}


}
