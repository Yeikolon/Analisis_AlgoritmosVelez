package vista;
import arreglo.BusquedaEnArreglo;
import lista.ListaEnlazadaSimple;

public class EjecucionAnalisis2 {
	
	public static void main(String[] args) {
		int[] tamanos = {1000, 5000, 10000, 20000, 50000, 100000};
		System.out.println("--Analisis Comparativo de Tiempos de Busqueda--");
		System.out.printf("%-15s %-35s %-35s%n", "Tamaño(n)", "Escenario A(Lista + B. Lineal) ns"
				, "Escenario B(Arreglo + B. Binaria) ns");
		System.out.println("-------------------------------------------------------------------------------------------");
		
		for(int n : tamanos) {
			ListaEnlazadaSimple lista = ListaEnlazadaSimple.crearListaConDatos(n);
			int valorABuscar = n - 1;
			long inicioLineal = System.nanoTime();
			lista.busquedaLineal(valorABuscar);
			long finLineal = System.nanoTime();
			long tiempoTotalLineal = finLineal - inicioLineal;
			
			int[] arreglo = BusquedaEnArreglo.crearArregloConDatos(n);
			long inicioBinario = System.nanoTime();
			BusquedaEnArreglo.busquedaBinaria(arreglo, valorABuscar);
			long finalBinario = System.nanoTime();
			long tiempoTotalBinario = finalBinario - inicioBinario;
			
			System.out.printf("%-15d %-35d %-35d%n", n, tiempoTotalLineal, tiempoTotalBinario);
		}
	}
	
}
