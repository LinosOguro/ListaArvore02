package view;

import br.edu.fateczl.arvore.inteiro.ArvoreInt.Arvore;

public class Exercicio02 {

	public static void main(String[] args) {
		int[] vetor = {12, 4, 16, 2, 8, 6};
		Arvore arvore = new Arvore();
		
		for (int i : vetor) {
			arvore.insert(i);
		}
		
		arvore.search(6);
		System.out.println();
		
		try {
			System.out.print("Posfixo antes: ");
			arvore.postfixSearch();
			System.out.println("\n");
		} catch (Exception e) {
			e.printStackTrace();
		}
		arvore.remove(12);

		try {
			System.out.print("Posfixo depois: ");
			arvore.postfixSearch();
			System.out.println();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
