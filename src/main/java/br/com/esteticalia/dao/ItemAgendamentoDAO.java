package br.com.esteticalia.dao;

import br.com.esteticalia.model.Agendamento;
import br.com.esteticalia.model.ItemAgendamento;
import br.com.esteticalia.model.Profissional;
import br.com.esteticalia.model.Servico;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ItemAgendamentoDAO {

    public void inserir(ItemAgendamento item) {

        String sql = """
        INSERT INTO servicos_agendamentos
        (agendamentos_id_agendamento,
         servicos_id_servico,
         valor_unitario,
         status_execucao)
        VALUES (?, ?, ?, ?)
        """;

        try (Connection conexao = Conexao.conectar(); PreparedStatement ps = conexao.prepareStatement(sql)) {
            ps.setInt(1, item.getAgendamento().getId_agendamento());
            ps.setInt(2, item.getServico().getId_servico());
            ps.setDouble(3, item.getValor());
            ps.setString(4, item.getStatus());

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println(" Erro ao cadastrar item do agendamento: " + e.getMessage());

        }
    }

    public List<ItemAgendamento> buscarItensPorAgendamento(int idAgendamento) {

        List<ItemAgendamento> lista = new ArrayList<>();

        String sql = """
                         SELECT
                          s.id_servico,
                          s.nome_servico,
                          s.valor_servico,
                                     
                          p.id_profissional,
                          p.nome_prof,
                          p.sobrenome_prof
                                             
                          FROM servicos_agendamentos sa
                                             
                          INNER JOIN servicos s
                          ON sa.servicos_id_servico = s.id_servico
                                     
                          INNER JOIN profissionais p
                          ON sa.id_profissional = p.id_profissional
                                             
                          WHERE sa.agendamentos_id_agendamento = ?;
                          """;

        try (Connection conexao = Conexao.conectar(); PreparedStatement ps = conexao.prepareStatement(sql)) {

            ps.setInt(1, idAgendamento);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Servico servico = new Servico();

                servico.setId_servico(rs.getInt("id_servico"));
                servico.setNome_servico(rs.getString("nome_servico"));
                servico.setValor_servico(rs.getDouble("valor_servico"));

                Profissional profissional = new Profissional();

                profissional.setId_profissional(rs.getInt("id_profissional"));
                profissional.setNome_prof(rs.getString("nome_prof"));
                profissional.setSobrenome_prof(rs.getString("sobrenome_prof"));

                ItemAgendamento item = new ItemAgendamento();

                item.setServico(servico);
                item.setProfissional(profissional);

                lista.add(item);

            }

        } catch (SQLException e) {

            System.out.println("Erro ao buscar itens: " + e.getMessage());

        }

        return lista;

    }

    public void salvarItens(Agendamento agendamento) {

        String sql = """
          INSERT INTO servicos_agendamentos
          (agendamentos_id_agendamento,
           servicos_id_servico,
           id_profissional,
           valor_unitario,
           quantidade)
          VALUES (?, ?, ?, ?, ?)
          """;

        try (Connection conexao = Conexao.conectar(); PreparedStatement ps = conexao.prepareStatement(sql)) {

            for (ItemAgendamento item : agendamento.getItens()) {

                if (item.getProfissional() != null) {

                }

                ps.setInt(1, agendamento.getId_agendamento());
                ps.setInt(2, item.getServico().getId_servico());
                ps.setInt(3, item.getProfissional().getId_profissional());
                ps.setDouble(4, item.getServico().getValor_servico());

                ps.setInt(5, 1);

                ps.executeUpdate();

            }

        } catch (SQLException e) {

            System.out.println("Erro ao salvar itens: " + e.getMessage());
        }
    }

}
