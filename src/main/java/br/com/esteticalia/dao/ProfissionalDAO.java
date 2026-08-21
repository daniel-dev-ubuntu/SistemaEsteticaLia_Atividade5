package br.com.esteticalia.dao;

import br.com.esteticalia.model.Profissional;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;



public class ProfissionalDAO {
    
    public void inserir(Profissional profissional) {
        
        String sql = """
          INSERT INTO profissionais
          (nome_prof,
           sobrenome_prof,
           endereco_prof,
           fone_prof,
           email_prof,
           cpf_prof,
           especialidade_prof,
           status_prof,
           percentual_comissao)
          VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
                     """;
        
        try (Connection conexao = Conexao.conectar();
             PreparedStatement ps = conexao.prepareStatement (sql))
        {
            
             ps.setString(1, profissional.getNome_prof());
             ps.setString(2, profissional.getSobrenome_prof());
             ps.setString(3, profissional.getEndereco_prof());
             ps.setString(4, "");
             ps.setString(5, "");
             ps.setString(6, profissional.getCpf_prof());
             ps.setString(7, profissional.getEspecialidade_prof());
             ps.setString(8, profissional.getStatus_prof());
             ps.setDouble(9, profissional.getPercentual_comissao());
            
             ps.executeUpdate();
            
            
        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar profissional: " + e.getMessage());
        }
    }  
    
    public List<Profissional> listarTodos() {
        List<Profissional> profissionais = new ArrayList<>();
        
        String sql = """
           SELECT
               id_profissional,
               nome_prof,
               sobrenome_prof,
               endereco_prof,
               fone_prof,
               email_prof,
               cpf_prof,
               especialidade_prof,
               status_prof,
               percentual_comissao
               FROM profissionais
               ORDER BY id_profissional
               """;
        
        try (Connection conexao = Conexao.conectar();
             PreparedStatement ps = conexao.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                
                Profissional profissional  = new Profissional(
                    rs.getString("nome_prof"),
                    rs.getString("sobrenome_prof"),
                    rs.getString("cpf_prof"),
                    rs.getString("especialidade_prof"),
                    rs.getDouble("percentual_comissao"),
                    rs.getString("status_prof")
                        
                 );
                
                profissional.setId_profissional(
                    rs.getInt("id_profissional")
                );
                
                profissional.setEndereco_prof(
                    rs.getString("endereco_prof")
                );
                
                profissional.setFone_prof(
                    rs.getString("fone_prof")
                );
                
                profissional.setEmail_prof(
                    rs.getString("email_prof")
                );
                
                profissionais.add(profissional);
     
            } 
            
          } catch (SQLException e) {
                    System.out.println(
                       "Erro ao listar profissionais: " + e.getMessage()
           ); 
        }
         return profissionais;
    }
    
    public void atualizarStatus(int idProfissional, String novoStatus) {
        
        String sql = """
          UPDATE profissionais
          SET status_prof = ?
          WHERE id_profissional = ?
          """;
        
        try (Connection conexao = Conexao.conectar();
             PreparedStatement ps = conexao.prepareStatement(sql)) {
            
            ps.setString(1, novoStatus);
            ps.setInt(2, idProfissional);
            
            ps.executeUpdate();
        } catch (SQLException e) {
           System.out.println(
                "Erro ao atualizar status do profissional: "
                + e.getMessage()
         );
            
     }
    
  }
    
    public boolean cpfExiste(String cpf) {
        
        String sql = """
          SELECT COUNT(*)
          FROM profissionais
          WHERE REPLACE(REPLACE(REPLACE(cpf_prof, '.', ''), '-', ''), ' ', '') = ?
          """;
        
        try (Connection conexao = Conexao.conectar();
             PreparedStatement ps = conexao.prepareStatement(sql)) {
            
            ps.setString(1, cpf.trim());
            
        try (ResultSet rs = ps.executeQuery()) {
            
            if (rs.next()) {
                return rs.getInt(1) > 0;
                
            }
          }
        } catch (SQLException e) {
            System.out.println("Erro ao verificar CPF: " + e.getMessage());
        }
        
        return false;
    }
    
    public void atualizarComissao(int idProfissional, double novaComissao) {
        
        String sql = """
           UPDATE profissionais
           SET percentual_comissao = ?
           WHERE id_profissional = ?
           """;
        
        try (Connection conexao = Conexao.conectar();
             PreparedStatement ps = conexao.prepareStatement(sql)) {
            
            ps.setDouble(1, novaComissao);
            ps.setInt(2, idProfissional);
            
            ps.executeUpdate();
            
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar comissão: " + e.getMessage()
            
            );
            
        }
    }
    
    public List<Profissional> buscar(String texto) {
        
        List<Profissional> profissionais = new ArrayList<>();
        
        String sql ="""
          SELECT
              id_profissional,
              nome_prof,
              sobrenome_prof,
              endereco_prof,
              fone_prof,
              email_prof,
              cpf_prof,
              especialidade_prof,
              status_prof,
              percentual_comissao
              FROM profissionais
              WHERE nome_prof LIKE ?
                 OR sobrenome_prof LIKE ?
                 OR cpf_prof LIKE ?
                 OR especialidade_prof LIKE ?
             ORDER BY id_profissional
             """;
        
        try (Connection conexao = Conexao.conectar();
             PreparedStatement ps = conexao.prepareStatement(sql)) {
            
            String busca = "%" + texto.trim() + "%";
                    
            ps.setString(1, busca);
            ps.setString(2, busca);
            ps.setString(3, busca);
            ps.setString(4, busca);
            
            try (ResultSet rs = ps.executeQuery()) {
                
                while (rs.next()) {
                    
                    Profissional profissional = new Profissional(
                    rs.getString("nome_prof"),
                    rs.getString("sobrenome_prof"),
                    rs.getString("cpf_prof"),
                    rs.getString("especialidade_prof"),
                    rs.getDouble("percentual_comissao"),
                    rs.getString("status_prof")
                    );
                    
                    profissional.setId_profissional(
                            rs.getInt("id_profissional")
                    );
                    
                    profissional.setEndereco_prof(
                            rs.getString("endereco_prof")
                    );
                    
                    profissional.setFone_prof(
                            rs.getString("fone_prof")
                    );
                    
                    profissional.setEmail_prof(
                            rs.getString("email_prof")
                    );
                    
                    profissionais.add(profissional);
                }
            }
        } catch (SQLException e) {
            
            System.out.println(
                 "Erro ao buscar profissionais: " + e.getMessage()
            );
        }
        
         return profissionais;
    }
       
}
