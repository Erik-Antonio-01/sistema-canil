package db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Cachorro;

public class CachorroDAO {
	private Connection conexao;
	
	public CachorroDAO() throws SQLException {
		this.conexao = FabricaDeConexoes.getConexao();
	}
	
	public void salvar(Cachorro cachorros) throws SQLException {
		String sql = "INSERT INTO cachorros (CAO_ID, CAO_NOME) VALUES (?, ?)";
		PreparedStatement stmt = conexao.prepareStatement(sql);
		stmt.setInt(1, cachorros.getId());
		stmt.setString(2, cachorros.getNome());
        stmt.executeUpdate();
        stmt.close();
	}
	public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM cachorros WHERE CAO_ID = ?";
        PreparedStatement stmt = conexao.prepareStatement(sql);
        stmt.setInt(1, id);
        stmt.executeUpdate();
        stmt.close();
    }
	public void alterar(Cachorro cachorros) throws SQLException {
        String sql = "UPDATE cachorros SET CAO_NOME = ? WHERE CAO_ID = ?";
        PreparedStatement stmt = conexao.prepareStatement(sql);
        stmt.setString(1, cachorros.getNome());
        stmt.setInt(2, cachorros.getId());
        stmt.executeUpdate();
        stmt.close();
    }
	public Cachorro buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM cachorros WHERE CAO_ID = ?";
        PreparedStatement stmt = conexao.prepareStatement(sql);
        stmt.setInt(1, id);
        ResultSet rs = stmt.executeQuery();
        
        Cachorro cachorro = null;
        if (rs.next()) {
            cachorro = new Cachorro(
                rs.getInt("id"),
                rs.getString("nome")
            );
        }

        rs.close();
        stmt.close();
        return cachorro;
    }
	
	public List<Cachorro> findAll() throws SQLException {
        String sql = "SELECT * FROM cachorros";
        PreparedStatement stmt = conexao.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();

        List<Cachorro> lista = new ArrayList<>();
        while (rs.next()) {
            Cachorro cachorro = new Cachorro(
                rs.getInt("CAO_ID"),
                rs.getString("CAO_NOME")
            );
            lista.add(cachorro);
        }

        rs.close();
        stmt.close();
        return lista;
    }

    public List<Cachorro> findByName(String nome) throws SQLException {
        String sql = "SELECT * FROM cachorros WHERE CAO_NOME LIKE ?";
        PreparedStatement stmt = conexao.prepareStatement(sql);
        stmt.setString(1, "%" + nome + "%");
        ResultSet rs = stmt.executeQuery();

        List<Cachorro> lista = new ArrayList<>();
        while (rs.next()) {
            Cachorro cachorro = new Cachorro(
                rs.getInt("CAO_ID"),
                rs.getString("CAO_NOME")
            );
            lista.add(cachorro);
        }

        rs.close();
        stmt.close();
        return lista;
    }

}
