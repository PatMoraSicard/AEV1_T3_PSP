/*AEV1_T3_PSP Hecho por Patricio Mora Sicard 2ºDAM 25/26*/

package fabrica;

import java.util.ArrayList;
import java.util.List;


/**
 * Clase que controla la fabricación
 */
public class Procesadora {
	

	/**
	 * @param args
	 * Punto de arranque de la clase Procesadora que controla 
	 * tiempos y el manejo de hilos 
	 */
	public static void main(String[] args) {
		
		long inicio = System.currentTimeMillis();
		
		if (args.length < 2) {
			System.out.println("Error: Se necesitan tipo y cantidad");
			return;
		}
        
	
		String tipo = args[0];
		int cantidad = Integer.parseInt(args[1]);
		

		
		System.out.println("\nINICIANDO FABRICACION DE " + cantidad + " CROQUETAS DE " + tipo);

		List<Thread> hilos = new ArrayList<>();
		int hilosActivos = 0;

		// Crear y lanzar hilos
		for (int i = 1; i <= cantidad; i++) {
			 int num = i;

			// Control simple del número de hilos activos
			if (hilosActivos >= 100) {
				try {
					System.out.println("\nDemasiados hilos activos, esperando 3 segundos...\n");
					Thread.sleep(3000);
					hilosActivos = 0; // Reiniciar contador
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}

			Thread hilo = new Thread(new Runnable() {
				public void run() {
					fabricarCroqueta(tipo, num);
				}
			});

			hilos.add(hilo);
			hilo.start();
			hilosActivos++;

			// Pequeña pausa entre lanzamientos
			try {
				Thread.sleep(10);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}

		// Esperar a que todos los hilos terminen
		for (Thread hilo : hilos) {
			try {
				hilo.join();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		
		long fin = System.currentTimeMillis();
		long tiempoTotal = fin - inicio;
		

		System.out.println("FABRICACION COMPLETADA!");
		System.out.println("Tipo " + tipo);
		System.out.println("Cantidad " + cantidad + " croquetas");
		System.out.println("Tiempo total " + tiempoTotal + " ms");
		System.out.println("Tiempo promedio " + (tiempoTotal / cantidad) + " ms/croqueta");
		System.out.println("TIEMPO_TOTAL " + tiempoTotal);
		System.out.println("");		


	}

	/**
	 * @param tipo
	 * @return
	 * Función que establece el tiempo de fabricación
	 */
	
	private static int obtenerTiempo(String tipo) {
		if (tipo.equalsIgnoreCase("jamon"))
			return 5000;
		if (tipo.equalsIgnoreCase("pollo"))
			return 6000;
		if (tipo.equalsIgnoreCase("bacalao"))
			return 7000;
		if (tipo.equalsIgnoreCase("queso"))
			return 8000;
		return 5000;
	}

	/**
	 * @param tipo
	 * @param numero
	 * Metodo que simula la fabricación de cada producto
	 */
	private static void fabricarCroqueta(String tipo, int numero) {
		int tiempo = obtenerTiempo(tipo);

		try {
			System.out.println("INICIO: Croqueta " + numero + " de " + tipo);

			// Simular fabricación
			Thread.sleep(tiempo);

			System.out.println("FIN: Croqueta " + numero + " de " + tipo);

		} catch (InterruptedException e) {
			System.out.println("CANCELADO: Croqueta " + numero + " de " + tipo);
		}
	}
}