package arreglo;

public class BusquedaEnArreglo {
	
	public static boolean busquedaBinaria(int[] arreglo, int valorBuscado) {
		int izquierda = 0;
		int derecha = arreglo.length - 1;
		boolean encontrado = false;
		
		while(izquierda <= derecha) {
			int medio = izquierda + (derecha-izquierda)/2;
			if(arreglo[medio] == valorBuscado) {
				encontrado = true;
			}
			
			if(arreglo[medio] < valorBuscado) {
				izquierda = medio + 1;
			}
			
			else {
				derecha = medio - 1;
			}
		}
		
		return encontrado;
	}
	
	public static int[] crearArregloConDatos(int cantidad) {
		int[] arreglo = new int[cantidad];
		for(int i = 0; i < cantidad; i++) {
			arreglo[i] = i;
		}
		return arreglo;
	}
	
}
