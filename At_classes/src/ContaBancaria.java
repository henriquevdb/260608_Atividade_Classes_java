import java.util.*;

public class ContaBancaria {
	
	Scanner teclado = new Scanner(System.in);
	
	String titular;
	double saldo;
	
	public void Cadastro() {
		System.out.print("Nome do titular: ");
		titular = teclado.nextLine();
		System.out.print("Quantidade de saldo: ");
		saldo = teclado.nextDouble();
	}
	public void Depositar() {
		double deposito;
		System.out.print("Digite a quantidade que será depositada: ");
		deposito = teclado.nextDouble();
		saldo = saldo + deposito;
	}
	public void Sacar() {
		if(saldo>0) {
			double saque;
			System.out.print("Digite a quantidade que será sacada: ");
			saque = teclado.nextDouble();
			saldo = saldo - saque;
		}
		else {
			System.out.print("Saque indísponivel \n");
		}
	}
	public void exibirSaldo(){
		System.out.print("Saldo atualizado: R$" + saldo);
	}
}
