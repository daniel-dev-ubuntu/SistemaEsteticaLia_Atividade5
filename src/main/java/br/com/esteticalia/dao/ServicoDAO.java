package br.com.esteticalia.dao;

import br.com.esteticalia.model.Servico;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ServicoDAO {

    public void inserir(Servico servico) {

        String sql = """
        INSERT INTO servicos
        (nome_servico,
         descricao_servico,
         valor_servico,
         duracao_servico,
         ativo_servico)
        VALUES (?, ?, ?, ?, ?)
        """;

        try (Connection conexao = Conexao.conectar(); PreparedStatement ps = conexao.prepareStatement(sql)) {
            ps.setString(1, servico.getNome_servico());
            ps.setString(2, servico.getDescricao_servico());
            ps.setDouble(3, servico.getValor_servico());
            ps.setInt(4, servico.getDuracao_servico());
            ps.setBoolean(5, servico.getAtivo_servico());

            ps.executeUpdate();

        } catch (SQLException e) {

            System.out.println("Erro: " + e.getMessage());
        }

    }

}
