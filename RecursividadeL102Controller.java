package controller;

public class RecursividadeL102Controller {

	public int MenorValor(int[] vetor, int posicao, int menor) {
		if (posicao == -1) { // Foi definida assim pois todo vetor, independentemente do tamanho, sempre
							 // chegará ao índica 0 se tiver seu índice sendo subtraído a cada 1 unidade e,
			                 // para que o algoritmo também análise o índice 0, foi escolhido o valor de -1
			                 // e assim todos os elementos teriam sido análisados e seria possível indicar o
			                 // menor valor.
			return menor;
		}
		else {
			if (vetor[posicao] < menor ){
				menor = vetor[posicao];
			}
			return MenorValor(vetor, posicao - 1, menor);
			                 // Foi definida assim enviado como parâmetros: o vetor, para que todos os 
			                 // elementos pudessem ser analisados; a posição, que seria o elemento atual a ser
			                 // comparado e o menor, que armazenaria o menor valor do vetor até o momento.
		}
		
	}
	
}

