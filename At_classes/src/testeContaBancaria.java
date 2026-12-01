public class testeContaBancaria {
	
	public static void main(String[] args) {
		ContaBancaria bank = new ContaBancaria();
		
		bank.Cadastro();
		bank.Depositar();
		bank.Sacar();
		bank.exibirSaldo();
		
	}
}