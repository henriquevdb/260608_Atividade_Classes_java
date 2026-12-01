import java.util.*;

public class Aluno {
	
	Scanner teclado = new Scanner(System.in);
	
	String nome;
	double media1 , media2, mediareal;
	int quantidade;
	
	public void informacoes() {
		System.out.print("Nome do Aluno: ");
		nome = teclado.nextLine();
		System.out.print("Nota1: ");
		media1 = teclado.nextInt();
		System.out.print("Nota2: ");
		media2 = teclado.nextInt();
	}
	
	public void calcularMedia() {
		quantidade++;
		mediareal = (media1 + media2) / 2;
		System.out.print("Média: " + mediareal + "\n");
	}
	public void checarAprovacao() {
		if(mediareal>=6) {
			System.out.println(nome + " está aprovado\n");
		}
		else {
			System.out.println(nome + " está reprovado\n");
		}
		teclado.nextLine();
	}
	
}
