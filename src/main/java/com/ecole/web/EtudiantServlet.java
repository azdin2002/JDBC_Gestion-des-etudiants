package com.ecole.web;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

import com.ecole.dao.EtudiantDaoImpl;
import com.ecole.dao.IEtudiantDao;
import com.ecole.model.Etudiant;

/**
 * Servlet implementation class EtudiantServlet
 */
@WebServlet("/EtudiantServlet")
public class EtudiantServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	 private IEtudiantDao etudiantDao;
	 
    /**
     * @see HttpServlet#HttpServlet()
     */
    public EtudiantServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see Servlet#init(ServletConfig)
	 */
	public void init(ServletConfig config) throws ServletException {
		// TODO Auto-generated method stub
		 etudiantDao = new EtudiantDaoImpl();
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String action = request.getParameter("action");

        if (action == null || action.equals("list")) {
            // afficher la liste
            List<Etudiant> etudiants = etudiantDao.listerEtudiants();
            request.setAttribute("etudiants", etudiants);
            request.getRequestDispatcher("liste.jsp").forward(request, response);

        } else if (action.equals("delete")) {
            // supprimer
            int id = Integer.parseInt(request.getParameter("id"));
            etudiantDao.supprimerEtudiant(id);
            response.sendRedirect("EtudiantServlet");

        } else if (action.equals("edit")) {
            // aller vers la page edit
            int id = Integer.parseInt(request.getParameter("id"));
            List<Etudiant> etudiants = etudiantDao.listerEtudiants();

            for (Etudiant e : etudiants) {
                if (e.getId() == id) {
                    request.setAttribute("etudiant", e);
                    break;
                }
            }
            request.getRequestDispatcher("edit.jsp").forward(request, response);
        }
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String action = request.getParameter("action");

        if (action.equals("add")) {
            int id = Integer.parseInt(request.getParameter("id"));
            String nom = request.getParameter("nom");
            double moyenne = Double.parseDouble(request.getParameter("moyenne"));

            Etudiant e = new Etudiant(id, nom, moyenne);
            etudiantDao.AjouterEtudiant(e);

        } else if (action.equals("update")) {
            int id = Integer.parseInt(request.getParameter("id"));
            String nom = request.getParameter("nom");
            double moyenne = Double.parseDouble(request.getParameter("moyenne"));

            Etudiant e = new Etudiant(id, nom, moyenne);
            etudiantDao.modifierEtudiant(e);
        }

        response.sendRedirect("EtudiantServlet");
    }
}

