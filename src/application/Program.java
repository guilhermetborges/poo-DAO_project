package application;

import java.util.List;

import db.DB;
import model.dao.DisciplinaDAO;
import model.dao.impl.DisciplinaDAOImpl;
import model.entities.Disciplina;

public class Program {

    public static void main(String[] args) {
        try {
            DisciplinaDAO disciplinaDAO = new DisciplinaDAOImpl();

            System.out.println("=== TESTE INSERT ===");
            Disciplina novaDisciplina = new Disciplina(0, "Programacao Orientada a Objetos", 80);
            disciplinaDAO.insert(novaDisciplina);
            System.out.println("Disciplina inserida com ID: " + novaDisciplina.getIdDisciplina());

            System.out.println();
            System.out.println("=== TESTE UPDATE ===");
            novaDisciplina.setNomeDisciplina("POO com JDBC");
            novaDisciplina.setCargaHoraria(96);
            disciplinaDAO.update(novaDisciplina);
            System.out.println("Disciplina atualizada: " + novaDisciplina);

            System.out.println();
            System.out.println("=== TESTE FINDBYID ===");
            Disciplina disciplinaEncontrada = disciplinaDAO.findById(novaDisciplina.getIdDisciplina());
            System.out.println("Resultado findById: " + disciplinaEncontrada);

            System.out.println();
            System.out.println("=== TESTE FINDALL ===");
            List<Disciplina> disciplinas = disciplinaDAO.findAll();
            for (Disciplina disciplina : disciplinas) {
                System.out.println(disciplina);
            }

            System.out.println();
            System.out.println("=== TESTE DELETEBYID ===");
            disciplinaDAO.deleteById(novaDisciplina.getIdDisciplina());
            System.out.println("Disciplina removida com sucesso. ID: " + novaDisciplina.getIdDisciplina());
        } finally {
            DB.closeConnection();
        }
    }
}
