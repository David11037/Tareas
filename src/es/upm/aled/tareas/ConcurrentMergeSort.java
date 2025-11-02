package es.upm.aled.tareas;

import java.util.Arrays;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ConcurrentMergeSort implements Callable<int[]> {
	
	private static ExecutorService ex;
	
	private int[] list;
	
	public ConcurrentMergeSort(int[] list) {
		this.list = list;
	}
	
	@Override
	public int[] call() throws Exception{
		//Caso base
				if (list.length == 1) {
					return list;
				}
				//Paso recursivo
				int[] left = Arrays.copyOfRange(list, 0, list.length/2); //0(N/2)
				int[] right = Arrays.copyOfRange(list, list.length/2, list.length); //0(N/2)
				//Ahora lo hago lanzando dos nuevos threads con dos nuevas tareas
				Callable<int[]> taskLeft = new ConcurrentMergeSort(left);
				Callable<int[]> taskRight = new ConcurrentMergeSort(right);
				Future<int[]> futureSortedLeft = ex.submit(taskLeft);
				Future<int[]> futureSortedRight = ex.submit(taskRight);
				int[] sortedLeft = futureSortedLeft.get();
				int[] sortedRight = futureSortedRight.get();
				
				//Ordeno la mitad izquierdo
				//int[] sortedLeft = mergeSort(left); //0(log SOMETHING_N)
				//Ordeno la mitad derecha
				//int[] sortedRight = mergeSort(right); //0(log SOMETHING_N)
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
	
	public static void main(String[] args){
		int[] listBazillion = new int[10000];
		for (int i = 0; i < listBazillion.length; i++) {
			listBazillion[i] = 10000 - i;
		}
		long t1 = System.nanoTime();
		
		try {
			ex = Executors.newCachedThreadPool();
			Callable<int[]> task = new ConcurrentMergeSort(listBazillion);
			Future<int[]> futureList = ex.submit(task);
			int[] sortedList = futureList.get();
		}catch (Exception e) {
		}finally {
				ex.shutdown();
		}
		long t2 = System.nanoTime();
		System.out.println("Esto tarda: " + (t2-t1));
	}
		
}
	

