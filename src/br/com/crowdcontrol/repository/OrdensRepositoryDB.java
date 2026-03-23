package br.com.crowdcontrol.repository;

import br.com.crowdcontrol.connection.ConnectionFactory;
import br.com.crowdcontrol.model.OrdensServico;
import br.com.crowdcontrol.model.StatusOs;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrdensRepositoryDB {

    // CREATE
    public void salvar(OrdensServico os) {

        String sql = "INSERT INTO ordem_servico (titulo, descricao, status, prioridade, solicitante, categoria, atribuida_para, local, prazo) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, os.getTitulo());
            stmt.setString(2, os.getDescricao());
            stmt.setString(3, os.getStatus().name());
            stmt.setString(4, os.getPrioridade());
            stmt.setString(5, os.getSolicitante());
            stmt.setString(6, os.getCategoria());
            stmt.setString(7, os.getAtribuidaPara());
            stmt.setString(8, os.getLocal());

            if (os.getPrazo() != null) {
                stmt.setDate(9, Date.valueOf(os.getPrazo()));
            } else {
                stmt.setDate(9, null);
            }

            stmt.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // READ
    public List<OrdensServico> listar() {

        List<OrdensServico> lista = new ArrayList<>();

        String sql = "SELECT * FROM ordem_servico";

        try (Connection conn = ConnectionFactory.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

                OrdensServico os = new OrdensServico(
                    rs.getInt("id"),
                    rs.getString("titulo"),
                    rs.getString("descricao"),
                    StatusOs.valueOf(rs.getString("status")),
                    rs.getString("prioridade"),
                    rs.getDate("prazo") != null ? rs.getDate("prazo").toLocalDate() : null,
                    rs.getString("atribuida_para"),
                    rs.getString("local")
                );

                os.setSolicitante(rs.getString("solicitante"));
                os.setCategoria(rs.getString("categoria"));

                lista.add(os);
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return lista;
    }

    // DELETE
    public void removerPorTitulo(String titulo) {

        String sql = "DELETE FROM ordem_servico WHERE titulo = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, titulo);
            stmt.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // UPDATE
    public void atualizar(OrdensServico os) {

        String sql = "UPDATE ordem_servico SET descricao=?, status=?, prioridade=?, solicitante=?, categoria=?, atribuida_para=?, local=?, prazo=? WHERE titulo=?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, os.getDescricao());
            stmt.setString(2, os.getStatus().name());
            stmt.setString(3, os.getPrioridade());
            stmt.setString(4, os.getSolicitante());
            stmt.setString(5, os.getCategoria());
            stmt.setString(6, os.getAtribuidaPara());
            stmt.setString(7, os.getLocal());

            if (os.getPrazo() != null) {
                stmt.setDate(8, Date.valueOf(os.getPrazo()));
            } else {
                stmt.setDate(8, null);
            }

            stmt.setString(9, os.getTitulo());

            stmt.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // BUSCAR
    public OrdensServico buscarPorTitulo(String titulo) {

        String sql = "SELECT * FROM ordem_servico WHERE titulo = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, titulo);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                OrdensServico os = new OrdensServico(
                    rs.getInt("id"),
                    rs.getString("titulo"),
                    rs.getString("descricao"),
                    StatusOs.valueOf(rs.getString("status")),
                    rs.getString("prioridade"),
                    rs.getDate("prazo") != null ? rs.getDate("prazo").toLocalDate() : null,
                    rs.getString("atribuida_para"),
                    rs.getString("local")
                );

                os.setSolicitante(rs.getString("solicitante"));
                os.setCategoria(rs.getString("categoria"));

                return os;
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return null;
    }

    // FILTRO
    public List<OrdensServico> listarPorStatus(StatusOs status) {

        List<OrdensServico> lista = new ArrayList<>();

        String sql = "SELECT * FROM ordem_servico WHERE status = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, status.name());
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                OrdensServico os = new OrdensServico(
                    rs.getInt("id"),
                    rs.getString("titulo"),
                    rs.getString("descricao"),
                    StatusOs.valueOf(rs.getString("status")),
                    rs.getString("prioridade"),
                    rs.getDate("prazo") != null ? rs.getDate("prazo").toLocalDate() : null,
                    rs.getString("atribuida_para"),
                    rs.getString("local")
                );

                os.setSolicitante(rs.getString("solicitante"));
                os.setCategoria(rs.getString("categoria"));

                lista.add(os);
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return lista;
    }
}
