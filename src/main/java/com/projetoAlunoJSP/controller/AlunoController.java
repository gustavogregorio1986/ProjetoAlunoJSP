package com.projetoAlunoJSP.controller;

import java.io.IOException;
import java.util.List;
import com.projetoAlunoJSP.entities.*;
import com.projetoAlunoJSP.persistence.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/AlunoController")
public class AlunoController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            AlunoDao dao = new AlunoDao();
            List<Aluno> alunos = dao.listar();
            request.setAttribute("listaAlunos", alunos);
        } catch (Exception e) {
            request.setAttribute("mensagem", "Erro ao listar alunos: " + e.getMessage());
        }

        request.getRequestDispatcher("index.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String nome = request.getParameter("nome");
        String idadeStr = request.getParameter("idade");

        try {
            Integer idade = (idadeStr != null && !idadeStr.trim().isEmpty())
                    ? Integer.valueOf(idadeStr.trim())
                    : null;

            Aluno aluno = new Aluno();
            aluno.setNome(nome);
            aluno.setIdade(idade);

            AlunoDao dao = new AlunoDao();
            dao.inserir(aluno);

            request.setAttribute("mensagem", "Aluno cadastrado com sucesso!");
        } catch (NumberFormatException e) {
            request.setAttribute("mensagem", "Idade inválida: digite apenas números.");
        } catch (Exception e) {
            request.setAttribute("mensagem", "Erro ao cadastrar aluno: " + e.getMessage());
        }

        doGet(request, response);
    }
}