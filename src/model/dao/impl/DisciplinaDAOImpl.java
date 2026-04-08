package model.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import db.DB;
import db.DBException;
import db.DbIntegrityException;
import model.dao.DisciplinaDAO;
import model.entities.Disciplina;

public class DisciplinaDAOImpl implements DisciplinaDAO {

    private final Connection conn;

    public DisciplinaDAOImpl() {
        this.conn = DB.getConnection();
    }

    @Override
    public void insert(Disciplina obj) {
        String sql = "INSERT INTO disciplina (nome_disciplina, carga_horaria) VALUES (?, ?)";

        try (PreparedStatement st = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            st.setString(1, obj.getNomeDisciplina());
            st.setInt(2, obj.getCargaHoraria());

            int rowsAffected = st.executeUpdate();

            if (rowsAffected == 0) {
                throw new DBException("Nenhuma linha foi inserida.");
            }

            try (ResultSet rs = st.getGeneratedKeys()) {
                if (rs.next()) {
                    obj.setIdDisciplina(rs.getInt(1));
                }
            }
        } catch (SQLException e) {
            throw new DBException("Erro ao inserir disciplina: " + e.getMessage());
        }
    }

    @Override
    public void update(Disciplina obj) {
        String sql = "UPDATE disciplina SET nome_disciplina = ?, carga_horaria = ? WHERE id_disciplina = ?";

        try (PreparedStatement st = conn.prepareStatement(sql)) {
            st.setString(1, obj.getNomeDisciplina());
            st.setInt(2, obj.getCargaHoraria());
            st.setInt(3, obj.getIdDisciplina());
            st.executeUpdate();
        } catch (SQLException e) {
            throw new DBException("Erro ao atualizar disciplina: " + e.getMessage());
        }
    }

    @Override
    public void deleteById(Integer id) {
        String sql = "DELETE FROM disciplina WHERE id_disciplina = ?";

        try (PreparedStatement st = conn.prepareStatement(sql)) {
            st.setInt(1, id);
            st.executeUpdate();
        } catch (SQLException e) {
            throw new DbIntegrityException("Erro ao deletar disciplina: " + e.getMessage());
        }
    }

    @Override
    public Disciplina findById(Integer id) {
        String sql = "SELECT id_disciplina, nome_disciplina, carga_horaria FROM disciplina WHERE id_disciplina = ?";

        try (PreparedStatement st = conn.prepareStatement(sql)) {
            st.setInt(1, id);

            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) {
                    return instantiateDisciplina(rs);
                }
                return null;
            }
        } catch (SQLException e) {
            throw new DBException("Erro ao buscar disciplina por ID: " + e.getMessage());
        }
    }

    @Override
    public List<Disciplina> findAll() {
        String sql = "SELECT id_disciplina, nome_disciplina, carga_horaria FROM disciplina ORDER BY id_disciplina";
        List<Disciplina> list = new ArrayList<>();

        try (PreparedStatement st = conn.prepareStatement(sql);
                ResultSet rs = st.executeQuery()) {

            while (rs.next()) {
                list.add(instantiateDisciplina(rs));
            }

            return list;
        } catch (SQLException e) {
            throw new DBException("Erro ao listar disciplinas: " + e.getMessage());
        }
    }

    private Disciplina instantiateDisciplina(ResultSet rs) throws SQLException {
        Disciplina disciplina = new Disciplina();
        disciplina.setIdDisciplina(rs.getInt("id_disciplina"));
        disciplina.setNomeDisciplina(rs.getString("nome_disciplina"));
        disciplina.setCargaHoraria(rs.getInt("carga_horaria"));
        return disciplina;
    }
}
