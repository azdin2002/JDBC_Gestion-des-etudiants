package com.ecole.dao;

import java.util.List;

import com.ecole.model.Etudiant;

public interface IEtudiantDao {
	
	void AjouterEtudiant (Etudiant e);
	
	List<Etudiant> listerEtudiants();
	
	void supprimerEtudiant(int id);
	
	void modifierEtudiant(Etudiant e);
	

}

