package br.com.crowdcontrol.repository;

import br.com.crowdcontrol.connection.ConnectionFactory;
import br.com.crowdcontrol.model.Usuario;
import br.com.crowdcontrol.model.TipoUsuario;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioRepositoryDB {

    // CREATE
    public void salvar(Usuario u) {

        String sql = "INSERT INTO usuario (nome, email, senha, cargo, departamento, status, telefone, tipo) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, u.getNome());
            stmt.setString(2, u.getEmail());
            stmt.setString(3, u.getSenha());
            stmt.setString(4, u.getCargo());
            stmt.setString(5, u.getDepartamento());
            stmt.setString(6, u.getStatus());
            stmt.setString(7, u.getTelefone());
            stmt.setString(8, u.getTipo().name());

            stmt.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // READ
    public List<Usuario> listar() {

        List<Usuario> lista = new ArrayList<>();

        String sql = "SELECT * FROM usuario";

        try (Connection conn = ConnectionFactory.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

                Usuario u = new Usuario(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("senha"),
                    rs.getString("email"),
                    rs.getString("cargo"),
                    rs.getString("departamento"),
                    rs.getString("status"),
                    rs.getString("telefone"),
                    TipoUsuario.valueOf(rs.getString("tipo"))
                );

                lista.add(u);
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return lista;
    }

    // DELETE
    public void removerPorEmail(String email) {

        String sql = "DELETE FROM usuario WHERE email = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);
            stmt.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // UPDATE
    public void atualizar(Usuario u) {

        String sql = "UPDATE usuario SET nome=?, senha=?, cargo=?, departamento=?, status=?, telefone=?, tipo=? WHERE email=?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, u.getNome());
            stmt.setString(2, u.getSenha());
            stmt.setString(3, u.getCargo());
            stmt.setString(4, u.getDepartamento());
            stmt.setString(5, u.getStatus());
            stmt.setString(6, u.getTelefone());
            stmt.setString(7, u.getTipo().name());
            stmt.setString(8, u.getEmail());

            stmt.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // BUSCAR
    public Usuario buscarPorEmail(String email) {

        String sql = "SELECT * FROM usuario WHERE email = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Usuario(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("senha"),
                    rs.getString("email"),
                    rs.getString("cargo"),
                    rs.getString("departamento"),
                    rs.getString("status"),
                    rs.getString("telefone"),
                    TipoUsuario.valueOf(rs.getString("tipo"))
                );
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return null;
    }
}
