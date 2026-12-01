import java.util.*;

public class Pessoa {

	Scanner teclado = new Scanner(System.in);
	
	String nome;
	int idade;
	int quantidade;
	
	public void pegarNome(){
		quantidade++;
		System.out.print("pessoa " + quantidade + " se chama: ");
		nome = teclado.nextLine();
	}
	public void pegarIdade(){
		System.out.print("pessoa " + quantidade + " tem __ anos: ");
		idade = teclado.nextInt();
		teclado.nextLine();
	}
	
	public void fazerAniversario(){
		idade++;
		System.out.print(nome + " fez aniversário e agora tem " + idade + " anos! \n\n");
	}
	public void exibirDados(){
		System.out.print("Seu nome é: " + nome + "\n");
		System.out.print("Tem: " + idade + " anos \n\n");
	}
	
}