package web;

import metier.ProductDaoImpl;
import entities.Product;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import util.HibernateConfig;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/products")
public class ProductServlet extends HttpServlet {

    private ProductDaoImpl productDao;

    @Override
    public void init() throws ServletException {
        ApplicationContext context = new AnnotationConfigApplicationContext(HibernateConfig.class);
        productDao = context.getBean(ProductDaoImpl.class);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Product> products = productDao.findAll();

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        out.println("<html><body>");
        out.println("<h1>Liste des produits</h1>");
        out.println("<table border='1'><tr><th>Nom</th><th>Prix</th><th>Catégorie</th></tr>");

        for (Product p : products) {
            String categoryName = (p.getCategory() != null) ? p.getCategory().getName() : "Sans catégorie";
            out.println("<tr><td>" + p.getName() + "</td><td>" + p.getPrice() + "</td><td>" + categoryName + "</td></tr>");
        }

        out.println("</table></body></html>");
    }
}
