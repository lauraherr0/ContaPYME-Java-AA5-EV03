package co.contapyme;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.sql.SQLException;
import java.util.UUID;

@WebServlet(urlPatterns = {"/ingreso", "/registro", "/panel", "/salir"})
public final class AccesoServlet extends HttpServlet {
    private final UsuarioDAO usuarios = new UsuarioDAO();

    @Override
    public void init() throws ServletException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException error) {
            throw new ServletException("No se encontró el conector MySQL.", error);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        switch (req.getServletPath()) {
            case "/ingreso", "/registro" -> mostrar(req, res, null);
            case "/panel" -> {
                var sesion = req.getSession(false);
                if (sesion == null || sesion.getAttribute("usuario") == null) {
                    res.sendRedirect(req.getContextPath() + "/ingreso");
                    return;
                }
                req.setAttribute("csrf", sesion.getAttribute("csrf"));
                req.getRequestDispatcher("/WEB-INF/panel.jsp").forward(req, res);
            }
            default -> res.sendError(405);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        var sesion = req.getSession(false);
        if (sesion == null || !(sesion.getAttribute("csrf") instanceof String token)
                || !token.equals(req.getParameter("csrf"))) {
            res.sendError(403);
            return;
        }
        if (req.getServletPath().equals("/salir")) {
            sesion.invalidate();
            res.sendRedirect(req.getContextPath() + "/ingreso");
            return;
        }
        boolean registro = req.getServletPath().equals("/registro");
        if (!registro && !req.getServletPath().equals("/ingreso")) {
            res.sendError(405);
            return;
        }
        String nombre = req.getParameter("usuario");
        String clave = req.getParameter("clave");
        if (nombre == null || !nombre.matches("[a-zA-Z0-9_.-]{3,32}")
                || clave == null || clave.isEmpty() || clave.length() > 128
                || (registro && clave.length() < 8)) {
            res.setStatus(400);
            mostrar(req, res, "Revisa el usuario y la longitud de la contraseña.");
            return;
        }
        try {
            if (registro) {
                if (!usuarios.registrar(new Usuario(nombre, Claves.hash(clave)))) {
                    res.setStatus(409);
                    mostrar(req, res, "El nombre de usuario ya está registrado.");
                    return;
                }
                sesion.setAttribute("registrado", Boolean.TRUE);
                res.sendRedirect(req.getContextPath() + "/ingreso");
                return;
            }
            Usuario usuario = usuarios.buscar(nombre);
            if (usuario == null || !Claves.coincide(clave, usuario.hash())) {
                res.setStatus(401);
                mostrar(req, res, "Usuario o contraseña incorrectos.");
                return;
            }
            // Cambia el identificador tras iniciar sesión y renueva el token.
            req.changeSessionId();
            sesion.setAttribute("usuario", usuario.nombre());
            sesion.setAttribute("csrf", UUID.randomUUID().toString());
            res.sendRedirect(req.getContextPath() + "/panel");
        } catch (SQLException | GeneralSecurityException error) {
            log("Error en el servicio de acceso", error);
            res.setStatus(503);
            mostrar(req, res, "Servicio temporalmente no disponible. Revisa la configuración de MySQL.");
        }
    }

    private void mostrar(HttpServletRequest req, HttpServletResponse res, String error)
            throws ServletException, IOException {
        var sesion = req.getSession();
        if (sesion.getAttribute("csrf") == null) {
            sesion.setAttribute("csrf", UUID.randomUUID().toString());
        }
        req.setAttribute("csrf", sesion.getAttribute("csrf"));
        req.setAttribute("registro", req.getServletPath().equals("/registro"));
        req.setAttribute("error", error);
        req.setAttribute("registrado", sesion.getAttribute("registrado"));
        sesion.removeAttribute("registrado");
        req.getRequestDispatcher("/WEB-INF/acceso.jsp").forward(req, res);
    }
}
