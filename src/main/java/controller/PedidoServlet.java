package controller;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import model.Pedido;

@WebServlet("/PedidoServlet")
public class PedidoServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Pegando os dados que o usuário digitou no HTML
        String nome = request.getParameter("txtNome");
        String rua = request.getParameter("txtRua");
        String bairro = request.getParameter("txtBairro");
        String num = request.getParameter("txtNumero");
        String fone = request.getParameter("txtTelefone");

        // Criando o objeto Pedido e preenchendo com os dados
        Pedido p = new Pedido();
        p.setNome(nome);
        p.setRua(rua);
        p.setBairro(bairro);
        p.setNumero(num);
        p.setTelefone(fone);

        // Conectando com o Banco de Dados (JPA) de um jeito simples
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("GasExpressPU");
        EntityManager em = emf.createEntityManager();

        // Salvando o pedido
        em.getTransaction().begin();
        em.persist(p);
        em.getTransaction().commit();

        // Mostrando na tela que deu certo
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h2>Pedido de " + nome + " enviado com sucesso!</h2>");
        out.println("<a href='index.html'>Fazer outro pedido</a>");
        out.println("</body></html>");
    }
}