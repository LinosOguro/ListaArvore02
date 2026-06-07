package view;

import br.edu.fateczl.arvore.caractere.ArvoreChar.Arvore;

public class Exercicio03 {

	public static void main(String[] args) {
		char[] vetor = {'k', 'd', 'm', 'b', 'f', 'l', 't', 'c', 'p', 'z', 'r'};
		Arvore arvore = new Arvore();
		
		for (char i : vetor) {
			arvore.insert(i);
		}
		
		arvore.remove('m');

		try {
			System.out.print("Prefixo: ");
			arvore.prefixSearch();
			System.out.println();
			System.out.print("Infixo: ");
			arvore.infixSearch();
			System.out.println();
			System.out.print("Posfixo: ");
			arvore.postfixSearch();
			System.out.println();
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		arvore.search('r');
	}
}
