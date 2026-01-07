package com.ecole.model;

public class Etudiant {
	
	private int  id;
	private double moyenne;
	private String  nom;
	

	public Etudiant(int id,String nom , double moyenne) {
		this.id = id;
		this.moyenne = moyenne;
		this.nom = nom;
	}
	
	public Etudiant() {
		super();
	}

	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public double getMoyenne() {
		return moyenne;
	}
	public void setMoyenne(double moyenne) {
		this.moyenne = moyenne;
	}
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	
}
