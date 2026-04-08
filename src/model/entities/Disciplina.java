package model.entities;

import java.io.Serializable;
import java.util.Objects;

public class Disciplina implements Serializable {

    private static final long serialVersionUID = 1L;

    private int idDisciplina;
    private String nomeDisciplina;
    private int cargaHoraria;

    public Disciplina() {
    }

    public Disciplina(int idDisciplina, String nomeDisciplina, int cargaHoraria) {
        this.idDisciplina = idDisciplina;
        this.nomeDisciplina = nomeDisciplina;
        this.cargaHoraria = cargaHoraria;
    }

    public int getIdDisciplina() {
        return idDisciplina;
    }

    public void setIdDisciplina(int idDisciplina) {
        this.idDisciplina = idDisciplina;
    }

    public String getNomeDisciplina() {
        return nomeDisciplina;
    }

    public void setNomeDisciplina(String nomeDisciplina) {
        this.nomeDisciplina = nomeDisciplina;
    }

    public int getCargaHoraria() {
        return cargaHoraria;
    }

    public void setCargaHoraria(int cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idDisciplina);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Disciplina)) {
            return false;
        }
        Disciplina other = (Disciplina) obj;
        return idDisciplina == other.idDisciplina;
    }

    @Override
    public String toString() {
        return "Disciplina{" +
                "idDisciplina=" + idDisciplina +
                ", nomeDisciplina='" + nomeDisciplina + '\'' +
                ", cargaHoraria=" + cargaHoraria +
                '}';
    }
}
