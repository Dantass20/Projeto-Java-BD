
package persistencia;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import modelo.Medico;


/**
 *
 * @author user
 */
public class MedicoDAO {
    
    protected static Connection connection;

protected static PreparedStatement st;

protected static ResultSet rs;

public static List<Medico> leTodos() throws Exception{

List<Medico> listMedicos = new ArrayList<Medico>();

try {

String sql = "SELECT * FROM MEDICO";

connection = GerenteDeConexao.getConnection();

st = connection.prepareStatement(sql);

rs = st.executeQuery();

while (rs.next()) {

Medico a = new Medico();

a.setMatricula(rs.getInt("matricula"));

a.setNome(rs.getString("nome"));

a.setIdade(rs.getInt("idade"));

a.setEndereco(rs.getString("endereco"));

a.setCpf(rs.getString("cpf"));

a.setSalario(rs.getDouble("salario"));

listMedicos.add(a);

}

st.close();

} catch (Exception e) {

System.out.println(e.getMessage());

}

return listMedicos;

}

public static Medico leUm(int matricula) throws Exception {

Medico medico = new Medico();

 try {

String sql = "SELECT * FROM Medico WHERE matricula = ?";

connection = GerenteDeConexao.getConnection();

st = connection.prepareStatement(sql);

st.setInt(1, matricula);

rs = st.executeQuery();

if (rs.next()) {

medico.setMatricula(rs.getInt("matricula"));

medico.setNome(rs.getString("nome"));

medico.setIdade(rs.getInt("idade"));

medico.setEndereco(rs.getString("endereco"));

medico.setCpf(rs.getString("cpf"));

medico.setSalario(rs.getDouble("salario"));

}

st.close();

} catch (SQLException e) {

System.out.println(e.getMessage());

}

return medico;

}

public static int grava(Medico medico) throws Exception {

int ret = 0;

try {

String sql = "INSERT INTO Medico (matricula,nome,idade,endereco,cpf,salario) VALUES (?, ?, ?, ?, ? ,?)";

connection = GerenteDeConexao.getConnection();

st = connection.prepareStatement(sql);

st.setInt(1, medico.getMatricula());

st.setString(2, medico.getNome());

st.setInt(3, medico.getIdade());

st.setString(4, medico.getEndereco());

st.setString(5, medico.getCpf());

st.setDouble(6, medico.getSalario());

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

String sql = "UPDATE medico SET nome = ?, idade = ?, endereco = ?, cpf = ?, salario = ?  WHERE matricula = ?";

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

String sql = "DELETE FROM medico WHERE matricula = ?";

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
