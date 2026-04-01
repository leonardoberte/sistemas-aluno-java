package app;

import java.util.ArrayList;
import java.util.Scanner;

import model.Alunos;

public class Principal {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayList<Alunos> alunos = new ArrayList<>();
		
		int opcao;
	
	do {
		System.out.println("=-=-=-=MENU=-=-=-=");
		System.out.println("1 - Cadastrar");
		System.out.println("2 - Medias");
		System.out.println("3 - Sair");
		System.out.println("Escolha uma opção");
		
		opcao = sc.nextInt();		
		//.nextInt(): espera o usuário digitar um número inteiro e retorna esse numero
		//Leia um numero inteiro digitado e guarde na variavel opção//
		sc.nextLine();//LIMPA BUFFER
		
		switch (opcao) {
		case 1: {
			System.out.println("Nome do Aluno");
			String nome = sc.next();
			
			System.out.println("Nota 1");
			double nt1 = sc.nextDouble();
			
			System.out.println("Nota 2");
			double nt2 = sc.nextDouble();
			
			System.out.println("Nota 3");
			double nt3 = sc.nextDouble();
			sc.nextLine();
			
			Alunos a = new Alunos(nome, nt1,nt2,nt3);
			alunos.add(a);
			
			System.out.println("Aluno Cadastrado");
			break;
			}
		case 2: {
			if(alunos.isEmpty()) {
				System.out.println("Nenhum aluno encontrado");
			}else {
				for(Alunos a: alunos) {
					
					double media = a.calcularMedia();				
					System.out.println("Nome: " + a.getNome()  );
					System.out.printf("Media: %.2f\n",  a.calcularMedia());
					
					if(media <= 5.5) {
						System.out.println("Reprovado");
					}else if(media < 7) {
						System.out.println("Recuperação");
					}else {
						System.out.println("Aprovado");
					}
				
					System.out.println("--------------");
				}
			
			}
				break;
		}
			
			case 3: {
			   System.out.println("ok, ssaindo...");
			   break;
		   }
		default:
			System.out.println("Opçao invalida");
		}
		
	}while(opcao != 3);
			sc.close();
		
		}
	
}
