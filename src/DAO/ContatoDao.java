/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import entidades.Contato;
import interfaces.ICRUDcontato;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import utils.ConectaDB;

public class ContatoDao implements ICRUDcontato {

    @Override
    public Contato inserir(Contato ct) {
        String sql = "INSERT INTO tb_contatos(nome, email, celular) VALUES (?, ?, ?)";
        try (Connection con = ConectaDB.getConexao();
             PreparedStatement stm = con.prepareStatement(sql)) {
            stm.setString(1, ct.getNome());
            stm.setString(2, ct.getEmail());
            stm.setString(3, ct.getCelular());
            stm.execute();
            return ct;
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao inserir contato: " + ex.getMessage());
            return null;
        }
    }

    @Override
    public Contato alterar(Contato ct) {
        String sql = "UPDATE tb_contatos SET nome = ?, email = ?, celular = ? WHERE id = ?";
        try (Connection con = ConectaDB.getConexao();
             PreparedStatement stm = con.prepareStatement(sql)) {
            stm.setString(1, ct.getNome());
            stm.setString(2, ct.getEmail());
            stm.setString(3, ct.getCelular());
            stm.setInt(4, ct.getId());
            stm.executeUpdate();
            return ct;
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao alterar contato: " + ex.getMessage());
            return null;
        }
    }

    @Override
    public void deletar(int id) {
        String sql = "DELETE FROM tb_contatos WHERE id = ?";
        try (Connection con = ConectaDB.getConexao();
             PreparedStatement stm = con.prepareStatement(sql)) {
            stm.setInt(1, id);
            stm.executeUpdate();
        } catch (SQLException ex) {
            if (ex.getSQLState() != null && ex.getSQLState().startsWith("23")) {
                JOptionPane.showMessageDialog(null, "Não é possível excluir este contato pois ele possui compromissos cadastrados.");
            } else {
                JOptionPane.showMessageDialog(null, "Erro ao excluir contato: " + ex.getMessage());
            }
        }
    }

    @Override
    public Contato consultar(int id) {
        String sql = "SELECT id, nome, email, celular FROM tb_contatos WHERE id = ?";
        try (Connection con = ConectaDB.getConexao();
             PreparedStatement stm = con.prepareStatement(sql)) {
            stm.setInt(1, id);
            try (ResultSet rs = stm.executeQuery()) {
                if (rs.next()) {
                    Contato ct = new Contato();
                    ct.setId(rs.getInt("id"));
                    ct.setNome(rs.getString("nome"));
                    ct.setEmail(rs.getString("email"));
                    ct.setCelular(rs.getString("celular"));
                    return ct;
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao consultar contato: " + ex.getMessage());
        }
        return null;
    }

    @Override
    public List<Contato> consultar() {
        List<Contato> lista = new ArrayList<>();
        String sql = "SELECT id, nome, email, celular FROM tb_contatos ORDER BY id";
        try (Connection con = ConectaDB.getConexao();
             PreparedStatement stm = con.prepareStatement(sql);
             ResultSet rs = stm.executeQuery()) {
            while (rs.next()) {
                Contato ct = new Contato();
                ct.setId(rs.getInt("id"));
                ct.setNome(rs.getString("nome"));
                ct.setEmail(rs.getString("email"));
                ct.setCelular(rs.getString("celular"));
                lista.add(ct);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao listar contatos: " + ex.getMessage());
        }
        return lista;
    }
}
