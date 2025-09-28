package com.scolarite;

public class Enseignant extends Personnel {
           private String matiereEnseignant;
           
           public Enseignant() {
        	   super();
        	   this.matiereEnseignant = "";
           }
           
           public Enseignant(String nom, byte age, String adresse, float salaire, String matiereEnseignant) {
        	   super(nom, age, adresse, salaire);
        	   this.matiereEnseignant = matiereEnseignant;
           }
           
           public Enseignant(Enseignant e) {
        	   super(e);
        	   this.matiereEnseignant = e.matiereEnseignant;
           }
           
           public void setEnseignant(String nom, byte age, String adresse, float salaire, String matiereEnseignant) {
        	   super.setPersonnel(nom, age, adresse, salaire);
        	   this.matiereEnseignant = matiereEnseignant;
           }

		   public String getMatiereEnseignant() {
			   return matiereEnseignant;
		   }
           
           public String toString() {
        	   return super.toString() + ", Matiere : " + matiereEnseignant;
           }
}
