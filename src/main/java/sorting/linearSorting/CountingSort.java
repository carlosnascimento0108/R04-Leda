package sorting.linearSorting;

import sorting.AbstractSorting;

/**
 * Classe que implementa a estratégia de Counting Sort vista em sala.
 *
 * Procure evitar desperdício de memória: AO INVÉS de alocar o array de contadores
 * com um tamanho arbitrariamente grande (por exemplo, com o maior valor de entrada possível),
 * aloque este array com o tamanho sendo o máximo inteiro presente no array a ser ordenado.
 *
 * Seu algoritmo deve assumir que o array de entrada nao possui numeros negativos,
 * ou seja, possui apenas numeros inteiros positivos e o zero.
 *
 */
public class CountingSort extends AbstractSorting<Integer> {

	@Override
	public void sort(Integer[] array, int leftIndex, int rightIndex) {
		int max = array[0];

		for(int i = leftIndex; i < rightIndex; i++) {
			if (array[i] > max) {
				max = array[i];
			}
		}

		int[] count = new int[max + 1];
		
		for (int i = leftIndex; i < rightIndex; i++) {
			if (array[i] >= 0) {
				count[array[i]]++;
			}
		}

		for (int j = 1; j < count.length; j++) {
			count[j] += count[j-1];
		}

		Integer[] output = new Integer[array.length];

		for (int i = rightIndex; i >= leftIndex; i--) {
			output[--count[array[i]]] = array[i];
		}

		for (int i = leftIndex, j = 0; i <= rightIndex; i++, j++) {
        array[i] = output[j];
    }

	}

}
