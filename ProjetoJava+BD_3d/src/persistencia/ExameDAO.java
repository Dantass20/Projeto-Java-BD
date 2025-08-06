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
import modelo.Exame;


/**
 *
 * @author user
 */
public class ExameDAO {
    
    protected static Connection connection;

protected static PreparedStatement st;

protected static ResultSet rs;

public static List<Exame> leTodos() throws Exception{

List<Exame> listExames = new ArrayList<Exame>();

try {

String sql = "SELECT * FROM EXAME";

connection = GerenteDeConexao.getConnection();

st = connection.prepareStatement(sql);

rs = st.executeQuery();

while (rs.next()) {

Exame exame = new Exame();

exame.setTipo(rs.getString("tipo"));

exame.setData(rs.getString("data"));

exame.setValor(rs.getDouble("valor"));

exame.setPlanodesaude(PlanoDeSaudeDAO.leUm((int) rs.getDouble("Plano de Saude_valor")));



listExames.add(exame);

}

st.close();

} catch (Exception e) {

System.out.println(e.getMessage());

}

return listExames;

}

public static Exame leUm(String tipo) throws Exception {

Exame exame = new Exame();

 try {

String sql = "SELECT * FROM Exame WHERE tipo = ?";

connection = GerenteDeConexao.getConnection();

st = connection.prepareStatement(sql);

st.setString(1, tipo);

rs = st.executeQuery();

if (rs.next()) {

exame.setTipo(rs.getString("tipo"));

exame.setData(rs.getString("data"));

exame.setValor(rs.getDouble("valor"));

exame.setPlanodesaude(PlanoDeSaudeDAO.leUm((int) rs.getDouble("Plano de Saude_valor")));



}

st.close();

} catch (SQLException e) {

System.out.println(e.getMessage());

}

return exame;

}

public static int grava(Exame exame) throws Exception {

int ret = 0;

try {

String sql = "INSERT INTO Exame (tipo,data,valor,Plano de Saude_valor) VALUES (?, ?, ?, ?)";

connection = GerenteDeConexao.getConnection();

st = connection.prepareStatement(sql);

st.setString(1, exame.getTipo());

st.setString(2, exame.getData());

st.setDouble(3, exame.getValor());

st.setDouble(4, exame.getPlanodesaude().getValor());




ret = st.executeUpdate();

 st.close();

} catch (SQLException e) {

System.out.println(e.getMessage());

}

return ret;

}

public static int altera(Exame exame) throws Exception {

int ret = 0;

try {

String sql = "UPDATE exame SET data = ?, valor = ?, Plano de Saude_valor = ?, WHERE tipo = ?";

connection = GerenteDeConexao.getConnection();

st = connection.prepareStatement(sql);

st.setString(1, exame.getData());

st.setDouble(2,exame.getValor());

st.setDouble(3,exame.getPlanodesaude().getValor());



ret = st.executeUpdate();

st.close();

} catch (SQLException e) {

System.out.println(e.getMessage());

}

return ret;

}

public static int exclui(String tipo) throws Exception {

int ret = 0;

try {

String sql = "DELETE FROM exame WHERE tipo = ?";

connection = GerenteDeConexao.getConnection();

st = connection.prepareStatement(sql);

st.setString(1, tipo);

ret = st.executeUpdate();

st.close();

} catch (SQLException e) {

System.out.println(e.getMessage());

}

return ret;

}
}
