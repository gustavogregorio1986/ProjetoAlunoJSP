package com.projetoAlunoJSP.persistence;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.projetoAlunoJSP.entities.*;

public class AlunoDao extends Dao {

	public void inserir(Aluno aluno) throws SQLException, ClassNotFoundException {
	    String sql = "INSERT INTO aluno (nome, idade) VALUES (?, ?)";
	    try {
	        open();
	        try (PreparedStatement stmt = con.prepareStatement(sql)) {
	            stmt.setString(1, aluno.getNome());
	            if (aluno.getIdade() != null) {
	                stmt.setInt(2, aluno.getIdade());
	            } else {
	                stmt.setNull(2, java.sql.Types.INTEGER);
	            }
	            stmt.executeUpdate();
	        }
	    } finally {
	        close();
	    }
	}

    public List<Aluno> listar() throws SQLException, ClassNotFoundException {
        String sql = "SELECT id, nome, idade FROM aluno ORDER BY nome";
        List<Aluno> lista = new ArrayList<>();
        try {
            open();
            try (PreparedStatement stmt = con.prepareStatement(sql);
                 ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    Aluno a = new Aluno();
                    a.setId(rs.getInt("id"));
                    a.setNome(rs.getString("nome"));
                    a.setIdade(rs.getInt("idade"));
                    lista.add(a);
                }
            }
        } finally {
            close();
        }
        return lista;
    }

    public Aluno buscarPorId(int id) throws SQLException, ClassNotFoundException {
        String sql = "SELECT id, nome, idade FROM aluno WHERE id = ?";
        try {
            open();
            try (PreparedStatement stmt = con.prepareStatement(sql)) {
                stmt.setInt(1, id);
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        Aluno a = new Aluno();
                        a.setId(rs.getInt("id"));
                        a.setNome(rs.getString("nome"));
                        a.setIdade(rs.getInt("idade"));
                        return a;
                    }
                }
            }
        } finally {
            close();
        }
        return null;
    }

    public void atualizar(Aluno aluno) throws SQLException, ClassNotFoundException {
        String sql = "UPDATE aluno SET nome = ?, idade = ? WHERE id = ?";
        try {
            open();
            try (PreparedStatement stmt = con.prepareStatement(sql)) {
                stmt.setString(1, aluno.getNome());
                stmt.setInt(2, aluno.getIdade());
                stmt.setInt(3, aluno.getId());
                stmt.executeUpdate();
            }
        } finally {
            close();
        }
    }

    public void excluir(int id) throws SQLException, ClassNotFoundException {
        String sql = "DELETE FROM aluno WHERE id = ?";
        try {
            open();
            try (PreparedStatement stmt = con.prepareStatement(sql)) {
                stmt.setInt(1, id);
                stmt.executeUpdate();
            }
        } finally {
            close();
        }
    }
}