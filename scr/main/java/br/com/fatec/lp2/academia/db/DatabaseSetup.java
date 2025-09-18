package br.com.fatec.lp2.academia.db;

import java.sql.Connection;
import java.sql.Statement;

public class DatabaseSetup {
    public static void criarTabelas() {
        String sqlAluno = """
            CREATE TABLE IF NOT EXISTS aluno (
                id IDENTITY PRIMARY KEY,
                nome VARCHAR(100),
                cpf VARCHAR(20),
                idade INT,
                matricula VARCHAR(20)
            );
            """;

        String sqlTreino = """
            CREATE TABLE IF NOT EXISTS treino (
                id IDENTITY PRIMARY KEY,
                nome VARCHAR(100),
                descricao VARCHAR(255),
                aluno_id BIGINT,
                CONSTRAINT fk_aluno FOREIGN KEY (aluno_id)
                REFERENCES aluno(id)
                ON DELETE CASCADE
            );
            """;

        try (Connection conn = Database.getConnection(); 
             Statement stmt = conn.createStatement()) {
            stmt.execute(sqlAluno);
            stmt.execute(sqlTreino);
            System.out.println("Tabelas criadas com sucesso!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
