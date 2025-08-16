//2. Criar uma aplicação em Java que tenha uma função recursiva que, recebendo um vetor de inteiros, o
//tamanho do vetor e o valor da úl�ma posição do vetor como o primeiro menor valor, retorne o menor
//valor con�do neste vetor.
//O Código deve apresentar, em formato de comentário, como foi definida a condição de parada;
//O Código deve apresentar, em formato de comentário, como foi definida a relação de chamada dos passos;

package view;

import javax.swing.JOptionPane;

import controller.RecursividadeL102Controller;

public class RecursividadeL102View {

	public static void main(String[] args) {
		
		RecursividadeL102Controller m = new RecursividadeL102Controller();
		int tamanho = Integer.parseInt(JOptionPane.showInputDialog("Digite o tamanho do vetor: "));
		int vetor[] = new int[tamanho];
		for (int i = 0; i < tamanho; i++){
			vetor[i] = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor do vetor na posição " +i+ ": "));
		}
		int menor = vetor[tamanho-1];
		JOptionPane.showMessageDialog(null, "O menor valor do vetor é " +m.MenorValor(vetor, tamanho - 1, menor));
			
	}
		
}
