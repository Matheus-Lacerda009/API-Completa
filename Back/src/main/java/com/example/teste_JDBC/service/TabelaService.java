package com.example.teste_JDBC.service;

import com.example.teste_JDBC.conexao.Conexao;
import com.example.teste_JDBC.model.Tabela;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class TabelaService {
    public List<Tabela> listar(){
        try {
            List<Tabela> tabelas = new ArrayList<>();
            String sql = "select * from Tabela";
            PreparedStatement pr = Conexao.conexao().prepareStatement(sql);
            ResultSet rs = pr.executeQuery();
            while(rs.next()){
                tabelas.add(new Tabela(rs.getLong("id"), rs.getString("nome")));
            }
            return tabelas;
        } catch(SQLException e){
            System.out.println("Erro na busca!");
            return null;
        }
    }

    public Tabela buscarPorId(Long id){
        try{
            String sql = "select * from Tabela where id = ?";
            PreparedStatement pr = Conexao.conexao().prepareStatement(sql);
            pr.setLong(1, id);
            ResultSet rs = pr.executeQuery();
            rs.next();
            return new Tabela(rs.getLong("id"), rs.getString("nome"));
        } catch (SQLException e) {
            System.out.println("Erro na busca!");
            return null;
        }
    }

    public Tabela salvar(Tabela tabela){
        try{
            String sql = "insert into Tabela (id, nome) values (default, ?)";
            PreparedStatement pr = Conexao.conexao().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            pr.setString(1, tabela.getNome());
            pr.executeUpdate();
            ResultSet rs = pr.getGeneratedKeys();
            rs.next();
            tabela.setId(rs.getLong("GENERATED_KEY"));
            return tabela;
        } catch (SQLException e){
            System.out.println("Erro ao salvar!" + e.getMessage());
            return null;
        }
    }

    public Tabela atualizar(Tabela atl){
        try {
            String sql = "update Tabela set nome = ? where id = ?";
            PreparedStatement pr = Conexao.conexao().prepareStatement(sql);
            pr.setString(1, atl.getNome());
            pr.setLong(2, atl.getId());
            pr.executeUpdate();
            return atl;
        } catch (SQLException e){
            System.out.println("Erro ao atualizar!");
            return null;
        }
    }

    public void deletar(Long id){
        try{
            String sql = "delete from Tabela where id = ?";
            PreparedStatement pr = Conexao.conexao().prepareStatement(sql);
            pr.setLong(1, id);
            pr.executeUpdate();
        } catch (SQLException e){
            System.out.println("Erro ao deletar!");
        }
    }
}
