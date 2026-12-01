import java.util.*;

public class Produto {
	Scanner teclado = new Scanner(System.in);
	
	String nome;
	double preco;
	double desconto;
	
	public void pegarDados(){
		System.out.print("Nome do Produto: ");
		nome = teclado.nextLine();
		System.out.print("Preço do Produto: ");
		preco = teclado.nextDouble();
		System.out.print("Desconto do Produto: ");
		desconto = teclado.nextDouble();
	}
	
	public void precoFinal(){
		desconto = desconto / 100;
		preco = preco - (preco * desconto);
		desconto = desconto * 100;
		System.out.print("o preco final do produto " + nome + " é " + preco
				+ " com " + desconto + "% de desconto aplicado");
		
	}
}
