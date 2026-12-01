
import java.util.*;

public class Rpg {

	Scanner teclado = new Scanner(System.in);
	
	String nome1, nome2;
	int vida1, vida2;
	int ataque1, ataque2;
	int defesa1, defesa2;
	int xp = 0;
	int win = 0;
	
	public void StatusChar1() {
		System.out.print("Inserir Status \n");
		System.out.print("Nome: ");
		nome1 = teclado.nextLine();
		System.out.print("Vida: ");
		vida1 = teclado.nextInt();
		System.out.print("Ataque: ");
		ataque1 = teclado.nextInt();
		System.out.print("Defesa: ");
		defesa1 = teclado.nextInt();
		teclado.nextLine();
	}
	public void StatusChar2() {
		System.out.print("\n Inserir Status \n");
		System.out.print("Nome: ");
		nome2 = teclado.nextLine();
		System.out.print("Vida: ");
		vida2 = teclado.nextInt();
		System.out.print("Ataque: ");
		ataque2= teclado.nextInt();
		System.out.print("Defesa: ");
		defesa2 = teclado.nextInt();
		teclado.nextLine();
	}
	public void SubirNivel1() {
		for(int i = xp; xp>=100 ; xp = xp - 100) {
			System.out.print("\n" + nome1 + " subiu de nível!!!\n");
			ataque1++;
			defesa1++;
			vida1++;
			System.out.print("Vida = " + vida1 + "\tAtaque = " + ataque1 + "\tDefesa = " + defesa1);
		}
	}
	public void SubirNivel2() {
		for(int i = xp; xp>=100 ; xp = xp - 100) {
			System.out.print("\n" + nome2 + " subiu de nível!!!\n");
			ataque2++;
			defesa2++;
			vida2++;
			System.out.print("Vida = " + vida2 + "\tAtaque = " + ataque2 + "\tDefesa = " + defesa2);
		}
	}
	public void Batalha() {
		System.out.print("\nQuantidade de xp da batalha: ");
		xp = teclado.nextInt();
		teclado.nextLine();
		while(vida1 > 0 && vida2 > 0) {
			System.out.print("Alvo: ");
			String alvo = teclado.nextLine();
			if(nome1.equals(alvo)) {
				vida1 = vida1 - (ataque2-defesa1);
				System.out.print(nome1 + " tomou " + (ataque2-defesa1) + " de dano  e ficou com " + vida1 + " de vida // press enter");
			}
			else if (nome2.equals(alvo)) {
				vida2 = vida2 - (ataque1-defesa2);
				System.out.print(nome2 + " tomou " + (ataque1-defesa2) + " de dano  e ficou com " + vida2 + " de vida // press enter");
			}
			else {
				System.out.print("Alvo inválido, tente novamente // press enter\n");
			}
			teclado.nextLine();
		}
		if(vida1<=0) {
			System.out.println(nome2 + " venceu e ganhou " + xp + " de xp na batalha");
			win = 1;
		}
		else if(vida2<=0) {
			System.out.println(nome1 + " venceu e ganhou " + xp + " de xp na batalha");
			win = 2;
		}
		
	}
}
