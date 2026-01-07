package com.ecole.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.ecole.model.Etudiant;

public class EtudiantDaoImpl implements IEtudiantDao {

	private Connection conn;
	
	public EtudiantDaoImpl() {
        conn = SingletonConnection.getConnection();
    }
	
	@Override
	public void AjouterEtudiant(Etudiant e) {
		try {
            String sql = "INSERT INTO ETUDIANT(id, nom, moyenne) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, e.getId());
            ps.setString(2, e.getNom());
            ps.setDouble(3, e.getMoyenne());
            ps.executeUpdate();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
		
	}

	@Override
	public List<Etudiant> listerEtudiants() {
		List<Etudiant> etudiants = new ArrayList<>();
        try {
            String sql = "SELECT * FROM ETUDIANT";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Etudiant e = new Etudiant();
                e.setId(rs.getInt("id"));
                e.setNom(rs.getString("nom"));
                e.setMoyenne(rs.getDouble("moyenne"));
                etudiants.add(e);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return etudiants;
	}

	@Override
	public void supprimerEtudiant(int id) {
		 try {
	            String sql = "DELETE FROM ETUDIANT WHERE id = ?";
	            PreparedStatement ps = conn.prepareStatement(sql);
	            ps.setInt(1, id);
	            ps.executeUpdate();
	        } catch (Exception ex) {
	            ex.printStackTrace();
	        }
		
	}

	@Override
	public void modifierEtudiant(Etudiant e) {
		try {
            String sql = "UPDATE ETUDIANT SET nom = ?, moyenne = ? WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, e.getNom());
            ps.setDouble(2, e.getMoyenne());
            ps.setInt(3, e.getId());
            ps.executeUpdate();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
		
	}

}
