package br.com.fatec.lp2.academia.repository;

import br.com.fatec.lp2.academia.db.Database;
import br.com.fatec.lp2.academia.model.Aluno;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlunoRepository {

    public Aluno salvar(Aluno aluno) {
        String sql = "INSERT INTO aluno (nome, cpf, idade, matricula) VALUES (?, ?, ?, ?)";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, aluno.getNome());
            ps.setString(2, aluno.getCpf());
            ps.setInt(3, aluno.getIdade());
            ps.setString(4, aluno.getMatricula());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    // podemos guardar o id se quisermos
                    long id = rs.getLong(1);
                    System.out.println("Aluno salvo com ID: " + id);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return aluno;
    }

    public List<Aluno> listarTodos() {
        List<Aluno> alunos = new ArrayList<>();
        String sql = "SELECT * FROM aluno";

        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Aluno a = new Aluno(
                        rs.getString("nome"),
                        rs.getString("cpf"),
                        rs.getInt("idade"),
                        rs.getString("matricula")
                );
                alunos.add(a);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return alunos;
    }
}
