package model;

public class Alunos {
	
	String nome;
	double nt1,nt2,nt3;
	
	public Alunos(String nome, double nt1, double nt2,double nt3) {
		this.nome = nome;
		this.nt1 = nt1;
		this.nt2 = nt2;
		this.nt3 = nt3;
	}

	//METODO PARA MEDIA
	public double calcularMedia() {
		return(nt1 + nt2 + nt3) /3;
	}
	
	//Metodo para Situação
	
	public String	situacao() {
		double media = calcularMedia();
		
	if(media <=5) {
		return("Reprovado");
	}else if(media <7) {
		return("Recuperação");
	}else{
		return("Aprovado");
	}
	}
	
public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public double getNt1() {
		return nt1;
	}

	public void setNt1(double nt1) {
		this.nt1 = nt1;
	}

	public double getNt2() {
		return nt2;
	}

	public void setNt2(double nt2) {
		this.nt2 = nt2;
	}

	public double getNt3() {
		return nt3;
	}

	public void setNt3(double nt3) {
		this.nt3 = nt3;
	}


}
