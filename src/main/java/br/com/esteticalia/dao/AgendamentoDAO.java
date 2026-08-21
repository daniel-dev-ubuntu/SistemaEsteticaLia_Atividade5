package br.com.esteticalia.dao;

import br.com.esteticalia.model.Agendamento;
import br.com.esteticalia.model.Profissional;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class AgendamentoDAO {

    public void inserir(Agendamento agendamento) {
        String sql = """
        INSERT INTO agendamentos
        (id_cliente,
         id_profissional,
         data_hora_agendamento,
         valor_total)
        VALUES (?, ?, ?, ?)
        """;

        try (Connection conexao = Conexao.conectar(); PreparedStatement ps = conexao.prepareStatement(
                sql,
                PreparedStatement.RETURN_GENERATED_KEYS);) {
            LocalDateTime dataHora
                    = LocalDateTime.of(
                            agendamento.getDataAgendamento(),
                            agendamento.getHoraInicio());

            Timestamp timestamp
                    = Timestamp.valueOf(dataHora);

            ps.setInt(1, agendamento.getCliente().getId_cliente());

            if (agendamento.getProfissional() != null) {
                ps.setInt(2, agendamento.getProfissional().getId_profissional());
            } else {
                ps.setNull(2, java.sql.Types.INTEGER);
            }

            ps.setTimestamp(3, timestamp);
            ps.setDouble(4, agendamento.getValor_total());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            if (rs.next()) {
                agendamento.setId_agendamento(rs.getInt(1));
            }

            ItemAgendamentoDAO itemDAO = new ItemAgendamentoDAO();

            itemDAO.salvarItens(agendamento);

        } catch (SQLException e) {
            System.out.println("Erro ao salvar agendamento: " + e.getMessage());
        }
    }

    public void atualizarValorTotal(Agendamento agendamento) {

        String sql = """
           UPDATE agendamentos
              SET valor_total = ?
            WHERE id_agendamento = ?
           """;

        try (Connection conexao = Conexao.conectar(); PreparedStatement ps = conexao.prepareStatement(sql)) {

            ps.setDouble(1, agendamento.getValor_total());
            ps.setInt(2, agendamento.getId_agendamento());

            ps.executeUpdate();

        } catch (SQLException e) {

            System.out.println("Erro ao atualizar valor: " + e.getMessage());
        }
    }

    public List<Agendamento> buscarAgendamentosPorTelefone(String telefone) {

        List<Agendamento> lista = new ArrayList<>();

        String sql = """
            SELECT 
                a.id_agendamento,
                a.data_hora_agendamento,
                a.valor_total,
                a.status_pagamento,
                c.nome_cliente,
                c.sobrenome_cliente,
                c.fone_cliente
                     
                     
                FROM agendamentos a
                     
                INNER JOIN clientes c
                    ON a.id_cliente = c.id_cliente
                     
            WHERE c.fone_cliente = ?
            ORDER BY a.data_hora_agendamento;
            """;

        try (Connection conexao = Conexao.conectar(); PreparedStatement ps = conexao.prepareStatement(sql)) {

            ps.setString(1, telefone);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Agendamento agendamento = new Agendamento();

                agendamento.setId_agendamento(rs.getInt("id_agendamento"));
                agendamento.setNomeCliente(rs.getString("nome_cliente"));
                agendamento.setFoneCliente(rs.getString("fone_cliente"));
                Timestamp ts = rs.getTimestamp("data_hora_agendamento");

                LocalDateTime dataHora
                        = ts.toLocalDateTime();

                agendamento.setDataAgendamento(dataHora.toLocalDate());
                agendamento.setHoraInicio(dataHora.toLocalTime());

                agendamento.setValor_total(rs.getDouble("valor_total"));
                agendamento.setStatusPagamento(rs.getString("status_pagamento"));

                ItemAgendamentoDAO itemDAO = new ItemAgendamentoDAO();

                agendamento.setItens(
                        itemDAO.buscarItensPorAgendamento(
                                agendamento.getId_agendamento()
                        )
                );

                lista.add(agendamento);

            }

            return lista;

        } catch (SQLException e) {
            System.out.println("Erro ao buscar agendamentos: " + e.getMessage());

            return lista;

        }

    }

    public List<Agendamento> listarTodos() {

        List<Agendamento> lista = new ArrayList<>();
        String sql = """
           SELECT
               a.id_agendamento,
               a.data_hora_agendamento,
               a.valor_total,
               a.status_pagamento,
                     
               c.nome_cliente,
               c.sobrenome_cliente,
               c.fone_cliente,
               
               p.id_profissional,
               p.nome_prof,
               p.sobrenome_prof
                     
            FROM agendamentos a
            
            INNER JOIN clientes c
                ON a.id_cliente = c.id_cliente
                     
            LEFT JOIN profissionais p
               ON a.id_profissional = p.id_profissional
                     
            ORDER BY a.data_hora_agendamento;
            """;

        try (Connection conexao = Conexao.conectar(); PreparedStatement ps = conexao.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Agendamento agendamento = new Agendamento();

                agendamento.setId_agendamento(rs.getInt("id_agendamento"));
                agendamento.setNomeCliente(rs.getString("nome_cliente"));
                agendamento.setFoneCliente(rs.getString("fone_cliente"));

                Timestamp ts = rs.getTimestamp("data_hora_agendamento");

                LocalDateTime dataHora = ts.toLocalDateTime();

                agendamento.setDataAgendamento(dataHora.toLocalDate());
                agendamento.setHoraInicio(dataHora.toLocalTime());

                agendamento.setValor_total(rs.getDouble("valor_total"));
                agendamento.setStatusPagamento(rs.getString("status_pagamento"));

                Profissional profissional = new Profissional();

                profissional.setId_profissional(rs.getInt("id_profissional"));
                profissional.setNome_prof(rs.getString("nome_prof"));
                profissional.setSobrenome_prof(rs.getString("sobrenome_prof"));

                agendamento.setProfissional(profissional);

                ItemAgendamentoDAO itemDAO = new ItemAgendamentoDAO();

                agendamento.setItens(
                        itemDAO.buscarItensPorAgendamento(
                                agendamento.getId_agendamento()));

                lista.add(agendamento);

            }

        } catch (SQLException e) {

            System.out.println("Erro ao listar agendamentos: " + e.getMessage());

        }

        return lista;
    }

    public void atualizarStatus(Agendamento agendamento) {
        String sql = """
        UPDATE agendamentos 
        SET status_pagamento = ?
        WHERE id_agendamento = ?
        """;

        try (Connection conexao = Conexao.conectar(); PreparedStatement ps = conexao.prepareStatement(sql)) {

            ps.setString(1, agendamento.getStatusPagamento());
            ps.setInt(2, agendamento.getId_agendamento());

            ps.executeUpdate();

        } catch (SQLException e) {

            System.out.println("Erro ao atualizar status: " + e.getMessage());
        }

    }

}
