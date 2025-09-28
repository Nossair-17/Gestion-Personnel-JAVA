package com.scolarite;

public class Personne {

	private String nom;
	private int age;
	
	public Personne()
	{
		this.nom = "";
		this.age = 0 ;
	}
	
	public Personne(String nom, int age ) {
		this.nom = nom;
		this.age = age;
	}
	
	 public Personne(Personne p) {
		 this.nom = p.nom;
		 this.age = p.age;
	 }
	 
	 public void setPersonne(String nom, int age) {
		 this.nom = nom;
		 this.age = age;
	 }

	public String getnom() {
		return nom;
	}

	public void setnom(String nom) {
	    this.nom = nom;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}
	
	public String toString() {
		return "Nom : " + nom +", Age : " + age ;
	}
}
