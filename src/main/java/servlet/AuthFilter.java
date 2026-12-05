package servlet;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebFilter("/private/*")
public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        HttpSession session = req.getSession(false);// Obtiene la sesión actual sin crear una nueva

        if (session == null || session.getAttribute(USER_SESSION_ENUM.USER_DATA.name()) == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp?loginRequired=true");
            return;
        }

        //todo ok -> continuar con la cadena de filtros
        chain.doFilter(request, response);
    }
}
