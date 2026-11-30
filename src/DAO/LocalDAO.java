package DAO;

import entidades.Local;
import interfaces.ICRUDLocal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import utils.ConectaDB;

/**
 *
 * @author gabriel_piske
 */
public class LocalDAO implements ICRUDLocal {

    @Override
    public Local inserir(Local loc) {
        String sql = "INSERT INTO tb_local(nome, endereco, nome_responsavel, celular_responsavel, email_responsavel) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = ConectaDB.getConexao();
             PreparedStatement stm = con.prepareStatement(sql)) {
            stm.setString(1, loc.getNome());
            stm.setString(2, loc.getEndereco());
            stm.setString(3, loc.getNomeResponsavel());
            stm.setString(4, loc.getCelularResponsavel());
            stm.setString(5, loc.getEmailResponsavel());
            stm.execute();
            return loc;
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao inserir local: " + ex.getMessage());
            return null;
        }
    }

    @Override
    public Local alterar(Local loc) {
        String sql = "UPDATE tb_local SET nome = ?, endereco = ?, nome_responsavel = ?, celular_responsavel = ?, email_responsavel = ? WHERE id = ?";
        try (Connection con = ConectaDB.getConexao();
             PreparedStatement stm = con.prepareStatement(sql)) {
            stm.setString(1, loc.getNome());
            stm.setString(2, loc.getEndereco());
            stm.setString(3, loc.getNomeResponsavel());
            stm.setString(4, loc.getCelularResponsavel());
            stm.setString(5, loc.getEmailResponsavel());
            stm.setInt(6, loc.getId());
            stm.executeUpdate();
            return loc;
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao alterar local: " + ex.getMessage());
            return null;
        }
    }

    @Override
    public void deletar(int id) {
        String sql = "DELETE FROM tb_local WHERE id = ?";
        try (Connection con = ConectaDB.getConexao();
             PreparedStatement stm = con.prepareStatement(sql)) {
            stm.setInt(1, id);
            stm.executeUpdate();
        } catch (SQLException ex) {
            if (ex.getSQLState() != null && ex.getSQLState().startsWith("23")) {
                JOptionPane.showMessageDialog(null, "Não é possível excluir este local pois ele possui compromissos cadastrados.");
            } else {
                JOptionPane.showMessageDialog(null, "Erro ao excluir local: " + ex.getMessage());
            }
        }
    }

    @Override
    public Local consultar(int id) {
        String sql = "SELECT id, nome, endereco, nome_responsavel, celular_responsavel, email_responsavel FROM tb_local WHERE id = ?";
        try (Connection con = ConectaDB.getConexao();
             PreparedStatement stm = con.prepareStatement(sql)) {
            stm.setInt(1, id);
            try (ResultSet rs = stm.executeQuery()) {
                if (rs.next()) {
                    Local loc = new Local();
                    loc.setId(rs.getInt("id"));
                    loc.setNome(rs.getString("nome"));
                    loc.setEndereco(rs.getString("endereco"));
                    loc.setNomeResponsavel(rs.getString("nome_responsavel"));
                    loc.setCelularResponsavel(rs.getString("celular_responsavel"));
                    loc.setEmailResponsavel(rs.getString("email_responsavel"));
                    return loc;
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao consultar local: " + ex.getMessage());
        }
        return null;
    }

    @Override
    public List<Local> consultar() {
        List<Local> lista = new ArrayList<>();
        String sql = "SELECT id, nome, endereco, nome_responsavel, celular_responsavel, email_responsavel FROM tb_local ORDER BY id";
        try (Connection con = ConectaDB.getConexao();
             PreparedStatement stm = con.prepareStatement(sql);
             ResultSet rs = stm.executeQuery()) {
            while (rs.next()) {
                Local loc = new Local();
                loc.setId(rs.getInt("id"));
                loc.setNome(rs.getString("nome"));
                loc.setEndereco(rs.getString("endereco"));
                loc.setNomeResponsavel(rs.getString("nome_responsavel"));
                loc.setCelularResponsavel(rs.getString("celular_responsavel"));
                loc.setEmailResponsavel(rs.getString("email_responsavel"));
                lista.add(loc);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao listar locais: " + ex.getMessage());
        }
        return lista;
    }
}
