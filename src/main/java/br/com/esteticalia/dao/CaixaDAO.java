package br.com.esteticalia.dao;

import br.com.esteticalia.model.Agendamento;
import br.com.esteticalia.model.Caixa;
import br.com.esteticalia.model.Profissional;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CaixaDAO {

    public void inserir(Caixa caixa) {
        String sql = """
        INSERT INTO caixa
        (id_profissional, id_agendamento, descricao, tipo_caixa, valor_caixa) 
        VALUES (?, ?, ?, ?, ?)
        """;

        try (Connection conexao = Conexao.conectar(); PreparedStatement ps = conexao.prepareStatement(sql)) {

            if (caixa.getProfissional() != null && caixa.getProfissional().getId_profissional() > 0) {
                ps.setInt(1, caixa.getProfissional().getId_profissional());
            } else {
                ps.setNull(1, java.sql.Types.INTEGER);
            }

            if (caixa.getAgendamento() != null && caixa.getAgendamento().getId_agendamento() > 0) {
                ps.setInt(2, caixa.getAgendamento().getId_agendamento());
            } else {
                ps.setNull(2, java.sql.Types.INTEGER);
            }

            ps.setString(3, caixa.getDescricao());

            String tipoNormalizado = caixa.getTipo_caixa() == null
                    ? "saida"
                    : caixa.getTipo_caixa().trim().toLowerCase();
            if (tipoNormalizado.startsWith("sa")) { // cobre "saída", "saida", "saidas"...
                tipoNormalizado = "saida";
            } else if (tipoNormalizado.startsWith("en")) { // cobre "entrada", "entradas"...
                tipoNormalizado = "entrada";
            }
            ps.setString(4, tipoNormalizado);
            ps.setDouble(5, caixa.getValor_caixa());

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Erro ao inserir no caixa: " + e.getMessage());
        }
    }

    public boolean existeLancamento(int idAgendamento, String descricao, double valor, Integer idProfissional) {
        String sql = """
            SELECT COUNT(*)
            FROM caixa
            WHERE id_agendamento = ? 
              AND descricao = ?
              AND valor_caixa = ?
              AND (
                     id_profissional = ?
                     OR (id_profissional IS NULL AND ? IS NULL)
                  )
            """;

        try (Connection conexao = Conexao.conectar(); PreparedStatement ps = conexao.prepareStatement(sql)) {

            ps.setInt(1, idAgendamento);
            ps.setString(2, descricao);
            ps.setDouble(3, valor);

            if (idProfissional != null) {
                ps.setInt(4, idProfissional);
                ps.setInt(5, idProfissional);
            } else {
                ps.setNull(4, java.sql.Types.INTEGER);
                ps.setNull(5, java.sql.Types.INTEGER);
            }

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao verificar lançamento: " + e.getMessage());
        }

        return false;
    }

    public List<Caixa> listarTodos() {
        List<Caixa> lista = new ArrayList<>();

        String sql = """
             SELECT 
                 c.id_caixa,
                 c.descricao,
                 c.data_hora_caixa,
                 c.tipo_caixa,
                 c.valor_caixa,
                 a.id_agendamento,
                 a.data_hora_agendamento,
                 cli.nome_cliente,
                 p.id_profissional,
                 p.nome_prof
             FROM caixa c
             LEFT JOIN agendamentos a ON c.id_agendamento = a.id_agendamento
             LEFT JOIN clientes cli ON a.id_cliente = cli.id_cliente
             LEFT JOIN profissionais p ON c.id_profissional = p.id_profissional
             ORDER BY c.id_caixa DESC;
        """;

        try (Connection conexao = Conexao.conectar(); PreparedStatement ps = conexao.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Caixa caixa = new Caixa();
                caixa.setId_caixa(rs.getInt("id_caixa"));
                caixa.setDescricao(rs.getString("descricao"));
                caixa.setTipo_caixa(rs.getString("tipo_caixa"));
                caixa.setValor_caixa(rs.getDouble("valor_caixa")); // Ajustado para double

                Timestamp tsCaixa = rs.getTimestamp("data_hora_caixa");
                if (tsCaixa != null) {
                    caixa.setData_hora_caixa(tsCaixa.toString());
                }

                if (rs.getObject("id_agendamento") != null) {
                    Agendamento agendamento = new Agendamento();
                    agendamento.setId_agendamento(rs.getInt("id_agendamento"));
                    agendamento.setNomeCliente(rs.getString("nome_cliente"));

                    Timestamp tsAg = rs.getTimestamp("data_hora_agendamento");
                    if (tsAg != null) {
                        LocalDateTime dataHora = tsAg.toLocalDateTime();
                        agendamento.setDataAgendamento(dataHora.toLocalDate());
                        agendamento.setHoraInicio(dataHora.toLocalTime());
                    }
                    caixa.setAgendamento(agendamento);
                }

                if (rs.getObject("id_profissional") != null) {
                    Profissional profissional = new Profissional();
                    profissional.setId_profissional(rs.getInt("id_profissional"));
                    profissional.setNome_prof(rs.getString("nome_prof"));
                    caixa.setProfissional(profissional);
                }

                lista.add(caixa);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar caixa: " + e.getMessage());
        }

        return lista;
    }

    public List<Caixa> buscar(String texto) {
        List<Caixa> lista = new ArrayList<>();

        String sql = """
           SELECT
              c.id_caixa,
              c.descricao,
              c.data_hora_caixa,
              c.tipo_caixa,
              c.valor_caixa,
              a.id_agendamento,
              a.data_hora_agendamento,
              cli.nome_cliente,
              p.id_profissional,
              p.nome_prof
           FROM caixa c
           LEFT JOIN agendamentos a ON c.id_agendamento = a.id_agendamento
           LEFT JOIN clientes cli ON a.id_cliente = cli.id_cliente
           LEFT JOIN profissionais p ON c.id_profissional = p.id_profissional
           WHERE LOWER(COALESCE(cli.nome_cliente, '')) LIKE ?
              OR LOWER(COALESCE(c.descricao, '')) LIKE ?
              OR LOWER(COALESCE(p.nome_prof, '')) LIKE ?
              OR LOWER(COALESCE(c.tipo_caixa, '')) LIKE ?
           ORDER BY c.id_caixa DESC
        """;

        try (Connection conexao = Conexao.conectar(); PreparedStatement ps = conexao.prepareStatement(sql)) {

            String busca = "%" + texto.trim().toLowerCase() + "%";
            ps.setString(1, busca);
            ps.setString(2, busca);
            ps.setString(3, busca);
            ps.setString(4, busca);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Caixa caixa = new Caixa();
                    caixa.setId_caixa(rs.getInt("id_caixa"));
                    caixa.setDescricao(rs.getString("descricao"));
                    caixa.setTipo_caixa(rs.getString("tipo_caixa"));
                    caixa.setValor_caixa(rs.getDouble("valor_caixa")); // Ajustado para double

                    Timestamp tsCaixa = rs.getTimestamp("data_hora_caixa");
                    if (tsCaixa != null) {
                        caixa.setData_hora_caixa(tsCaixa.toString());
                    }

                    if (rs.getObject("id_agendamento") != null) {
                        Agendamento agendamento = new Agendamento();
                        agendamento.setId_agendamento(rs.getInt("id_agendamento"));
                        agendamento.setNomeCliente(rs.getString("nome_cliente"));

                        Timestamp tsAg = rs.getTimestamp("data_hora_agendamento");
                        if (tsAg != null) {
                            LocalDateTime dataHora = tsAg.toLocalDateTime();
                            agendamento.setDataAgendamento(dataHora.toLocalDate());
                            agendamento.setHoraInicio(dataHora.toLocalTime());
                        }
                        caixa.setAgendamento(agendamento);
                    }

                    if (rs.getObject("id_profissional") != null) {
                        Profissional profissional = new Profissional();
                        profissional.setId_profissional(rs.getInt("id_profissional"));
                        profissional.setNome_prof(rs.getString("nome_prof"));
                        caixa.setProfissional(profissional);
                    }

                    lista.add(caixa);
                }
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar no caixa: " + e.getMessage());
        }

        return lista;
    }
}
