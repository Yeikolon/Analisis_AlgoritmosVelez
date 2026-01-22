package lista;

public class ListaEnlazadaSimple {
	public Nodo cabeza;
	
	public boolean busquedaLineal(int valorBuscado) {
		Nodo actual = cabeza;
		boolean encontrado = false;
		while(actual != null) {
			if(actual.dato == valorBuscado) {
				encontrado = true;
			}
			actual = actual.siguiente;
		}
		return encontrado;
	}
	
	public static ListaEnlazadaSimple crearListaConDatos(int cantidad) {
		ListaEnlazadaSimple lista = new ListaEnlazadaSimple();
		for(int i = 0; i < cantidad; i++) {
			lista.insertar(i);
		}
		return lista;
	}
	
	public void insertar(int dato) {
		Nodo nuevo = new Nodo(dato);
		nuevo.setSiguiente(cabeza);
		cabeza = nuevo;
	}
	
}
