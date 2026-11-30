package DAO;

import entidades.Compromisso;
import entidades.Contato;
import entidades.Local;
import interfaces.ICRUDCompromisso;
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
public class CompromissoDAO implements ICRUDCompromisso {

    @Override
    public Compromisso inserir(Compromisso comp) {
        String sql = "INSERT INTO tb_compromissos(id_contato, id_local, data, hora, observacao) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = ConectaDB.getConexao();
             PreparedStatement stm = con.prepareStatement(sql)) {
            stm.setInt(1, comp.getContato().getId());
            stm.setInt(2, comp.getLocal().getId());
            stm.setString(3, comp.getData());
            stm.setString(4, comp.getHora());
            stm.setString(5, comp.getObservacao());
            stm.execute();
            return comp;
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao inserir compromisso: " + ex.getMessage());
            return null;
        }
    }

    @Override
    public Compromisso alterar(Compromisso comp) {
        String sql = "UPDATE tb_compromissos SET id_contato = ?, id_local = ?, data = ?, hora = ?, observacao = ? WHERE id = ?";
        try (Connection con = ConectaDB.getConexao();
             PreparedStatement stm = con.prepareStatement(sql)) {
            stm.setInt(1, comp.getContato().getId());
            stm.setInt(2, comp.getLocal().getId());
            stm.setString(3, comp.getData());
            stm.setString(4, comp.getHora());
            stm.setString(5, comp.getObservacao());
            stm.setInt(6, comp.getId());
            stm.executeUpdate();
            return comp;
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao alterar compromisso: " + ex.getMessage());
            return null;
        }
    }

    @Override
    public void deletar(int id) {
        String sql = "DELETE FROM tb_compromissos WHERE id = ?";
        try (Connection con = ConectaDB.getConexao();
             PreparedStatement stm = con.prepareStatement(sql)) {
            stm.setInt(1, id);
            stm.executeUpdate();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao excluir compromisso: " + ex.getMessage());
        }
    }

    @Override
    public Compromisso consultar(int id) {
        String sql = "SELECT c.id, c.data, c.hora, c.observacao, "
                   + "ct.id AS contato_id, ct.nome AS contato_nome, ct.email AS contato_email, ct.celular AS contato_celular, "
                   + "l.id AS local_id, l.nome AS local_nome, l.endereco AS local_endereco, "
                   + "l.nome_responsavel, l.celular_responsavel, l.email_responsavel "
                   + "FROM tb_compromissos c "
                   + "INNER JOIN tb_contatos ct ON c.id_contato = ct.id "
                   + "INNER JOIN tb_local l ON c.id_local = l.id "
                   + "WHERE c.id = ?";
        try (Connection con = ConectaDB.getConexao();
             PreparedStatement stm = con.prepareStatement(sql)) {
            stm.setInt(1, id);
            try (ResultSet rs = stm.executeQuery()) {
                if (rs.next()) {
                    return mapearCompromisso(rs);
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao consultar compromisso: " + ex.getMessage());
        }
        return null;
    }

    @Override
    public List<Compromisso> consultar() {
        List<Compromisso> lista = new ArrayList<>();
        String sql = "SELECT c.id, c.data, c.hora, c.observacao, "
                   + "ct.id AS contato_id, ct.nome AS contato_nome, ct.email AS contato_email, ct.celular AS contato_celular, "
                   + "l.id AS local_id, l.nome AS local_nome, l.endereco AS local_endereco, "
                   + "l.nome_responsavel, l.celular_responsavel, l.email_responsavel "
                   + "FROM tb_compromissos c "
                   + "INNER JOIN tb_contatos ct ON c.id_contato = ct.id "
                   + "INNER JOIN tb_local l ON c.id_local = l.id "
                   + "ORDER BY c.id";
        try (Connection con = ConectaDB.getConexao();
             PreparedStatement stm = con.prepareStatement(sql);
             ResultSet rs = stm.executeQuery()) {
            while (rs.next()) {
                lista.add(mapearCompromisso(rs));
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao listar compromissos: " + ex.getMessage());
        }
        return lista;
    }

    private Compromisso mapearCompromisso(ResultSet rs) throws SQLException {
        Contato ct = new Contato();
        ct.setId(rs.getInt("contato_id"));
        ct.setNome(rs.getString("contato_nome"));
        ct.setEmail(rs.getString("contato_email"));
        ct.setCelular(rs.getString("contato_celular"));

        Local loc = new Local();
        loc.setId(rs.getInt("local_id"));
        loc.setNome(rs.getString("local_nome"));
        loc.setEndereco(rs.getString("local_endereco"));
        loc.setNomeResponsavel(rs.getString("nome_responsavel"));
        loc.setCelularResponsavel(rs.getString("celular_responsavel"));
        loc.setEmailResponsavel(rs.getString("email_responsavel"));

        Compromisso comp = new Compromisso();
        comp.setId(rs.getInt("id"));
        comp.setContato(ct);
        comp.setLocal(loc);
        comp.setData(rs.getString("data"));
        comp.setHora(rs.getString("hora"));
        comp.setObservacao(rs.getString("observacao"));
        return comp;
    }
}
