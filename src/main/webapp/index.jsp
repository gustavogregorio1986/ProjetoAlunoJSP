<%
    if (request.getAttribute("listaAlunos") == null && request.getAttribute("mensagem") == null) {
        response.sendRedirect(request.getContextPath() + "/AlunoController");
        return;
    }
%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.projetoAlunoJSP.entities.Aluno" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Cadastro e Consulta de Alunos</title>
</head>
<body>
    <h2>Cadastro de Aluno</h2>

    <form action="AlunoController" method="post">
        <div>
            <label for="nome">Nome:</label><br>
            <input type="text" id="nome" name="nome" required>
        </div>
        <br>
        <div>
            <label for="idade">Idade:</label><br>
            <input type="number" id="idade" name="idade" min="0" required>
        </div>
        <br>
        <button type="submit">Cadastrar</button>
    </form>

    <%
        String mensagem = (String) request.getAttribute("mensagem");
        if (mensagem != null) {
    %>
        <p><strong><%= mensagem %></strong></p>
    <%
        }
    %>

    <hr>

    <h2>Consulta de Alunos</h2>

    <table border="1" cellpadding="6" cellspacing="0">
        <thead>
            <tr>
                <th>ID</th>
                <th>Nome</th>
                <th>Idade</th>
            </tr>
        </thead>
        <tbody>
        <%
            List<Aluno> lista = (List<Aluno>) request.getAttribute("listaAlunos");
            if (lista != null && !lista.isEmpty()) {
                for (Aluno a : lista) {
        %>
            <tr>
                <td><%= a.getId() %></td>
                <td><%= a.getNome() %></td>
                <td><%= a.getIdade() != null ? a.getIdade() : "" %></td>
            </tr>
        <%
                }
            } else {
        %>
            <tr>
                <td colspan="3">Nenhum aluno encontrado.</td>
            </tr>
        <%
            }
        %>
        </tbody>
    </table>
</body>
</html>