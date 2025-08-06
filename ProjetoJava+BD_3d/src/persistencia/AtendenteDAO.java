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
import modelo.Atendente;

/**
 *
 * @author user
 */
public class AtendenteDAO {
    
    
    protected static Connection connection;

protected static PreparedStatement st;

protected static ResultSet rs;

public static List<Atendente> leTodos() throws Exception{

List<Atendente> listAtendentes = new ArrayList<Atendente>();

try {

String sql = "SELECT * FROM ATENDENTE";

connection = GerenteDeConexao.getConnection();

st = connection.prepareStatement(sql);

rs = st.executeQuery();

while (rs.next()) {

Atendente a = new Atendente();

a.setMatricula(rs.getInt("matricula"));

a.setNome(rs.getString("nome"));

a.setIdade(rs.getInt("idade"));

a.setEndereco(rs.getString("endereco"));

a.setCpf(rs.getString("cpf"));

a.setSalario(rs.getDouble("salario"));

listAtendentes.add(a);

}

st.close();

} catch (Exception e) {

System.out.println(e.getMessage());

}

return listAtendentes;

}

public static Atendente leUm(int matricula) throws Exception {

Atendente atendente = new Atendente();

 try {

String sql = "SELECT * FROM Atendente WHERE matricula = ?";

connection = GerenteDeConexao.getConnection();

st = connection.prepareStatement(sql);

st.setInt(1, matricula);

rs = st.executeQuery();

if (rs.next()) {

atendente.setMatricula(rs.getInt("matricula"));

atendente.setNome(rs.getString("nome"));

atendente.setIdade(rs.getInt("idade"));

atendente.setEndereco(rs.getString("endereco"));

atendente.setCpf(rs.getString("cpf"));

atendente.setSalario(rs.getDouble("salario"));

}

st.close();

} catch (SQLException e) {

System.out.println(e.getMessage());

}

return atendente;

}

public static int grava(Atendente atendente) throws Exception {

int ret = 0;

try {

String sql = "INSERT INTO Atendente (matricula,nome,idade,endereco,cpf,salario) VALUES (?, ?, ?, ?, ? ,?)";

connection = GerenteDeConexao.getConnection();

st = connection.prepareStatement(sql);

st.setInt(1, atendente.getMatricula());

st.setString(2, atendente.getNome());

st.setInt(3, atendente.getIdade());

st.setString(4, atendente.getEndereco());

st.setString(5, atendente.getCpf());

st.setDouble(6, atendente.getSalario());

ret = st.executeUpdate();

 st.close();

} catch (SQLException e) {

System.out.println(e.getMessage());

}

return ret;

}

public static int altera(String nome,int matricula, int idade, 
        double salario, String cpf, String endereco) throws Exception {

int ret = 0;

try {

String sql = "UPDATE atendente SET nome = ?, idade = ?, endereco = ?, cpf = ?, salario = ?  WHERE matricula = ?";

connection = GerenteDeConexao.getConnection();

st = connection.prepareStatement(sql);

st.setString(1,nome);

st.setInt(2,idade);

st.setString(3,endereco);

st.setString(4,cpf);

st.setDouble(5,salario);

st.setInt(6,matricula);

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

String sql = "DELETE FROM atendente WHERE matricula = ?";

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
