package view;

import br.edu.fateczl.arvore.inteiro.ArvoreInt.Arvore;

public class Exercicio01 {

	public static void main(String[] args) {
		int[] vetor = {30, 15, 60, 10, 20, 40, 80};
		Arvore arvore = new Arvore();
		
		for (int i : vetor) {
			arvore.insert(i);
		}

		try {
			System.out.print("Prefixo: ");
			arvore.prefixSearch();
			System.out.println("");
			System.out.print("Infixo: ");
			arvore.infixSearch();
			System.out.println("");
			System.out.print("Posfixo: ");
			arvore.postfixSearch();
			System.out.println("");
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		System.out.println("\nAtravessamento Infixo sempre mostra em orderm crescente");
		
		System.out.print("\nEm ordem após remover 60: ");
		arvore.remove(60);
		
		try {
			arvore.infixSearch();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
