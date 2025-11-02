package es.upm.aled.tareas;

import java.util.Arrays;

public class MergeSort {
	
	private static int[] mergeSort(int[] list) {
		//Caso base
		if (list.length == 1) {
			return list;
		}
		//Paso recursivo
		int[] left = Arrays.copyOfRange(list, 0, list.length/2); //0(N/2)
		int[] right = Arrays.copyOfRange(list, list.length/2, list.length); //0(N/2)
		//Ordeno la mitad izquierdo
		int[] sortedLeft = mergeSort(left); //0(log SOMETHING_N)
		//Ordeno la mitad derecha
		int[] sortedRight = mergeSort(right); //0(log SOMETHING_N)
		//Creo el array en el que pondremos los numeros ordenados 
		int[] sortedMerged = new int[list.length];
		int iMerged = 0, iLeft = 0, iRight = 0;
		while(iLeft < sortedLeft.length || iRight < sortedRight.length) {
			//SI el izquierdo se me acabó
			if(iLeft == sortedLeft.length) {
				sortedMerged[iMerged] = sortedRight[iRight];
				iRight++;
				iMerged++;
			}
			else if(iRight == sortedRight.length) {
				sortedMerged[iMerged] = sortedLeft[iLeft];
				iLeft++;
				iMerged++;
			}
			else if (sortedLeft[iLeft] <= sortedRight[iRight]) {
				//Cojo del array izquierdo
				sortedMerged[iMerged] = sortedLeft[iLeft];
				iLeft++;
				iMerged++;
			}
			else if (sortedLeft[iLeft] > sortedRight[iRight]) {
				//Cojo el array derecho
				sortedMerged[iMerged] = sortedRight[iRight];
				iRight++;
				iMerged++;
			}
		}
		return sortedMerged;
	}
	
	
	public static void main(String[] args) {
		int[] list = {31, 29, 27, 25, 23, 21, 19, 17, 15, 13, 11, 9, 7, 5, 3, 1};
		int[] listBazillion = new int[10000];
		for (int i = 0; i < listBazillion.length; i++) {
			listBazillion[i] = 10000 - i;
		}
		long t1 = System.nanoTime();
		int[] listOrdenada = mergeSort(listBazillion);
		long t2 = System.nanoTime();
		System.out.println("Esto tarda: " + (t2-t1));
//		System.out.println("Ordenado:");
//		for(int v: listOrdenada) {
//			System.out.println(v);
//		}
	}

}
