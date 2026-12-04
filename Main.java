package ecole;

public class Main {

	public static void main(String[] args) {
		Etudiant e1=new Etudiant("pren","maryam","maryam@isgb.tn","ET01",5);
		e1.ajouterNote(15.0);
		e1.ajouterNote(16.5);
		
		Etudiant e2=new Etudiant("prenom","aya","aya@isgb.tn","ET02",5);
		e2.ajouterNote(13.0);
		e2.ajouterNote(14.5);
		
		Enseignant p1=new Enseignant("ensgnant","ali","ali@isgb.tn","math",40);
		Enseignant p2=new Enseignant("ensg","maha","maha@isgb.tn","arabe",30);
		Personne[] personne= {e1,e2,p1,p2};
		for(Personne p:personne) {
			p.afficherInfos();
		}
		Cours c1=new Cours("poo",p1,10);
		c1.inscrireEtudiant(e1);
		c1.inscrireEtudiant(e2);
		c1.afficherMeilleurEtudiant();

	}

}
