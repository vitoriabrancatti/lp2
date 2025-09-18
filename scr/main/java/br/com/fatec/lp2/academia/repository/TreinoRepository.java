package br.com.fatec.lp2.academia.repository;

import br.com.fatec.lp2.academia.db.Database;
import br.com.fatec.lp2.academia.model.Treino;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TreinoRepository {

    public Treino salvar(Treino treino, long alunoId) {
        String sql = "INSERT INTO treino (nome, descricao, aluno_id) VALUES (?, ?, ?)";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, treino.getNome());
            ps.setString(2, treino.getDescricao());
            ps.setLong(3, alunoId);

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    long id = rs.getLong(1);
                    System.out.println("Treino salvo com ID: " + id);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return treino;
    }

    public List<Treino> listarPorAluno(long alunoId) {
        List<Treino> treinos = new ArrayList<>();
        String sql = "SELECT * FROM treino WHERE aluno_id = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, alunoId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Treino t = new Treino(
                            rs.getString("nome"),
                            rs.getString("descricao")
                    );
                    treinos.add(t);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return treinos;
    }
}
