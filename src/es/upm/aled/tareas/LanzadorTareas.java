package es.upm.aled.tareas;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class LanzadorTareas {
	
	public static void main(String[] args) {
		try {
		//Creo el servicio de ejecución de Threads
		int cores = Runtime.getRuntime().availableProcessors();
		//Creamos tantos Threads como procesadores tiene el ordenador
		ExecutorService executor = Executors.newFixedThreadPool(cores);
		//Crear tareas
		Callable<Integer> tarea1 = new Tarea(500,24);
		//Envía las tareas al servicio de ejecución
		Future<Integer> resultadoFuturo = executor.submit(tarea1);
		//Este código NO SE BLOQUEA hasta que termine la tarea
		System.out.println("Hago cosas");
		// Esperar a que termine las tareas
		//Este código se bloquea hasta que termine la tarea
			int resultado = resultadoFuturo.get();
			System.out.println(resultado);
		} catch (InterruptedException | ExecutionException e) {
			// TODO Auto-generated catch block
		}
	}
}
