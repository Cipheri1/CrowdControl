package br.com.crowdcontrol.repository;

import br.com.crowdcontrol.connection.ConnectionFactory;
import br.com.crowdcontrol.model.Chamado;
import br.com.crowdcontrol.model.StatusChamado;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ChamadosRepositoryDB {

    // CREATE
    public void salvar(Chamado c) {

        String sql = "INSERT INTO chamado (titulo, descricao, solicitante, categoria, atribuida_para, prioridade, status) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, c.getTitulo());
            stmt.setString(2, c.getDescricao());
            stmt.setString(3, c.getSolicitante());
            stmt.setString(4, c.getCategoria());
            stmt.setString(5, c.getAtribuidaPara());
            stmt.setString(6, c.getPrioridade());
            stmt.setString(7, c.getStatus().name());

            stmt.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // READ
    public List<Chamado> listar() {

        List<Chamado> lista = new ArrayList<>();

        String sql = "SELECT * FROM chamado";

        try (Connection conn = ConnectionFactory.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

                Chamado c = new Chamado(
                    rs.getString("titulo"),
                    rs.getString("descricao"),
                    rs.getString("solicitante"),
                    rs.getString("categoria"),
                    rs.getString("prioridade"),
                    StatusChamado.valueOf(rs.getString("status"))
                );

                c.setId(rs.getInt("id"));
                c.setAtribuidaPara(rs.getString("atribuida_para"));

                lista.add(c);
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return lista;
    }

    // DELETE
    public void removerPorId(int id) {

        String sql = "DELETE FROM chamado WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // UPDATE
    public void atualizar(Chamado c) {

        String sql = "UPDATE chamado SET titulo=?, descricao=?, solicitante=?, categoria=?, atribuida_para=?, prioridade=?, status=? WHERE id=?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, c.getTitulo());
            stmt.setString(2, c.getDescricao());
            stmt.setString(3, c.getSolicitante());
            stmt.setString(4, c.getCategoria());
            stmt.setString(5, c.getAtribuidaPara());
            stmt.setString(6, c.getPrioridade());
            stmt.setString(7, c.getStatus().name());
            stmt.setInt(8, c.getId());

            stmt.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // BUSCAR
    public Chamado buscarPorId(int id) {

        String sql = "SELECT * FROM chamado WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                Chamado c = new Chamado(
                    rs.getString("titulo"),
                    rs.getString("descricao"),
                    rs.getString("solicitante"),
                    rs.getString("categoria"),
                    rs.getString("prioridade"),
                    StatusChamado.valueOf(rs.getString("status"))
                );

                c.setId(rs.getInt("id"));
                c.setAtribuidaPara(rs.getString("atribuida_para"));

                return c;
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return null;
    }
}
