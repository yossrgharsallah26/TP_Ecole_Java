package ecole;

public class Cours {
private String intitule;
private Enseignant responsable;
private Etudiant[] etudiants;
private int nbEtudiants;

public Cours(String intitule,Enseignant responsable,int capaciteMax) {
	this.intitule=intitule;
	this.responsable=responsable;
	this.etudiants=new Etudiant[capaciteMax];
	this.nbEtudiants=0;
}
public boolean inscrireEtudiant(Etudiant e) {
	if(e==null || nbEtudiants >= etudiants.length) {
		return false;
	}
	etudiants[nbEtudiants]=e;
	nbEtudiants++;
	return true;
}
public Etudiant meilleurEtudiant() {
	if(nbEtudiants==0) {
		return null;
		
	}
	Etudiant meilleur=etudiants[0];
	for(int i=1;i<nbEtudiants;i++) {
		if(etudiants[i].calculerMoyenne()>meilleur.calculerMoyenne()) {
			meilleur=etudiants[i];
		}
	}
	return meilleur;
}
public void afficherMeilleurEtudiant() {
	Etudiant meilleur=meilleurEtudiant();
	System.out.println("cours:"+intitule);
	if(responsable != null) {
		System.out.println("responsable:"+responsable.getPrenom()+" "+responsable.getNom());
	}
	if(meilleur==null) {
		System.out.println("aucun etudiant inscrit");}
	else {
		System.out.println("meilleur etudiant");
		meilleur.afficherInfos();
	}
	
		
	
}
}
