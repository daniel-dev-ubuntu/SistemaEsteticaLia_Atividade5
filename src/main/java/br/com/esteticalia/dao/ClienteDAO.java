package br.com.esteticalia.dao;

import br.com.esteticalia.model.Cliente;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

public class ClienteDAO {

    public void inserir(Cliente cliente) {

        String sql = """
        INSERT INTO clientes
        (nome_cliente,
         sobrenome_cliente,
         fone_cliente,
         email_cliente)
        VALUES (?, ?, ?, ?)
        """;

        try (Connection conexao = Conexao.conectar(); PreparedStatement ps = conexao.prepareStatement(
                sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, cliente.getNome_cliente());
            ps.setString(2, cliente.getSobrenome_cliente());
            ps.setString(3, cliente.getFone_cliente());
            ps.setString(4, cliente.getEmail_cliente());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            if (rs.next()) {
                cliente.setId_cliente(rs.getInt(1));
            }

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar cliente: " + e.getMessage());
        }
    }

    public Cliente buscarPorTelefone(String telefone) {

        String sql = """
            SELECT * FROM clientes
            WHERE fone_cliente = ?
           """;

        try (Connection conexao = Conexao.conectar(); PreparedStatement ps = conexao.prepareStatement(sql)) {

            ps.setString(1, telefone);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Cliente cliente = new Cliente();

                cliente.setId_cliente(rs.getInt("id_cliente"));
                cliente.setNome_cliente(rs.getString("nome_cliente"));
                cliente.setSobrenome_cliente(rs.getString("sobrenome_cliente"));
                cliente.setFone_cliente(rs.getString("fone_cliente"));
                cliente.setEmail_cliente(rs.getString("email_cliente"));

                return cliente;

            }

        } catch (SQLException e) {

            System.out.println("Erro ao buscar cliente: " + e.getMessage());
        }
        return null;

    }

    public Cliente buscarPorEmail(String email) {

        String sql = """
           SELECT * FROM clientes
           WHERE email_cliente = ?
           """;

        try (Connection conexao = Conexao.conectar(); PreparedStatement ps = conexao.prepareStatement(sql)) {

            ps.setString(1, email);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Cliente cliente = new Cliente();

                cliente.setId_cliente(rs.getInt("id_cliente"));
                cliente.setNome_cliente(rs.getString("nome_cliente"));
                cliente.setSobrenome_cliente(rs.getString("sobrenome_cliente"));
                cliente.setFone_cliente(rs.getString("fone_cliente"));
                cliente.setEmail_cliente(rs.getString("email_cliente"));

                return cliente;

            }

        } catch (SQLException e) {

            System.out.println("Erro ao busbar cliente por e-mail: " + e.getMessage());
        }

        return null;
    }
}
