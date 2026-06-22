package com.example.teste_JDBC.conexao;

import java.sql.DriverManager;
import java.sql.Connection;

public class Conexao {
    private static final String URL = "jdbc:mysql://localhost:3306/Teste";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    public static Connection conectar() {
        try{
            return DriverManager.getConnection(URL, USER, PASSWORD);

        } catch(Exception e){
            System.out.println("Erro na conexão!");
            return null;

        }
    }
}
