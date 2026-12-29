package examen;

import java.util.ArrayList;

public class seance {
	
	private String nom ;
	private double  duree;
	static  int nb_p = 5;
	public static String type;
	private ArrayList<String>personne= new ArrayList<>();
	private ArrayList<Integer>id= new ArrayList<>();
		
	public seance(String nom, Double duree , String type ) {
		this.nom = nom;
		this.duree = duree;
		this.type= type;
		
	}
	public void ajout(String nom , Integer id) {
	if (seance.type = "OUVERTS") {
		personne.add(nom);
		id.add(id);
	}
	
		
	}
	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public double getDuree() {
		return duree;
	}

	public void setDuree(Double duree) {
		this.duree = duree;
	}

	public static int getNb_p() {
		return nb_p;
	}

	public static void setNb_b(int nb_p) {
		seance.nb_p = nb_p;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}
	
}
