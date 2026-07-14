package db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Raca;

public class RacaDAO {
	private Connection conexao;
	
	public RacaDAO() throws SQLException {
        this.conexao = FabricaDeConexoes.getConexao();
    }

    public void salvar(Raca raca) throws SQLException {
        String sql = "INSERT INTO racas (RAC_ID, RAC_NOME, RAC_CARACTERISTICAS) VALUES (?, ?, ?)";
        PreparedStatement stmt = conexao.prepareStatement(sql);
        stmt.setInt(1, raca.getId());
        stmt.setString(2, raca.getNome());
        stmt.setString(3, raca.getCaracteristicas());
        stmt.executeUpdate();
        stmt.close();
    }

    public void alterar(Raca raca) throws SQLException {
        String sql = "UPDATE racas SET RAC_NOME = ?, RAC_CARACTERISTICAS = ? WHERE RAC_ID = ?";
        PreparedStatement stmt = conexao.prepareStatement(sql);
        stmt.setString(1, raca.getNome());
        stmt.setString(2, raca.getCaracteristicas());
        stmt.setInt(3, raca.getId());
        stmt.executeUpdate();
        stmt.close();
    }

    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM racas WHERE RAC_ID = ?";
        PreparedStatement stmt = conexao.prepareStatement(sql);
        stmt.setInt(1, id);
        stmt.executeUpdate();
        stmt.close();
    }

    public Raca buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM racas WHERE RAC_ID = ?";
        PreparedStatement stmt = conexao.prepareStatement(sql);
        stmt.setInt(1, id);
        ResultSet rs = stmt.executeQuery();

        Raca raca = null;
        if (rs.next()) {
            raca = new Raca(
                rs.getInt("RAC_ID"),
                rs.getString("RAC_NOME"),
                rs.getString("RAC_CARACTERISTICAS")
            );
        }

        rs.close();
        stmt.close();
        return raca;
    }

    public List<Raca> findAll() throws SQLException {
        String sql = "SELECT * FROM racas";
        PreparedStatement stmt = conexao.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();

        List<Raca> lista = new ArrayList<>();
        while (rs.next()) {
            Raca raca = new Raca(
                rs.getInt("RAC_ID"),
                rs.getString("RAC_NOME"),
                rs.getString("RAC_CARACTERISTICAS")
            );
            lista.add(raca);
        }

        rs.close();
        stmt.close();
        return lista;
    }

    public List<Raca> findByName(String nome) throws SQLException {
        String sql = "SELECT * FROM racas WHERE RAC_NOME LIKE ?";
        PreparedStatement stmt = conexao.prepareStatement(sql);
        stmt.setString(1, "%" + nome + "%");
        ResultSet rs = stmt.executeQuery();

        List<Raca> lista = new ArrayList<>();
        while (rs.next()) {
            Raca raca = new Raca(
                rs.getInt("RAC_ID"),
                rs.getString("RAC_NOME"),
                rs.getString("RAC_CARACTERISTICAS")
            );
            lista.add(raca);
        }

        rs.close();
        stmt.close();
        return lista;
    }

}
