package integercontainers;

/**
 * Pila dinámica, estructura LIFO: el último en entrar es el primero en salir.
 * Almacena elementos de tipo Integer.
 */
public class IntegerStack {

	/**
	 * Nodo de la pila: guarda un valor y la referencia al nodo que tiene debajo.
	 */
	private static class Node {
		Integer value;
		Node next;

		Node(Integer value, Node next) {
			this.value = value;
			this.next = next;
		}
	}

	/**
	 * Nodo situado en la cima (null si la pila está vacía).
	 */
	private Node top;

	/**
	 * Número de elementos de la pila.
	 */
	private int size;

	/**
	 * Constructor que inicializa una pila vacía
	 */
	public IntegerStack() {
		top = null;
		size = 0;
	}

	/**
	 * "Apila" el elemento pasado como parámetro, este nuevo nodo pasa a estar en la
	 * cima.
	 *
	 * @param numero {@link Integer} Elemento que se apila y pasa a estar en la
	 *               cima.
	 */
	public void push(Integer numero) {
		top = new Node(numero, top);
		size++;
	}

	/**
	 * Extrae el elemento situado en la cima de la pila y lo devuelve.
	 * 
	 * @return {@link Integer} el elemento de la cima, o null si la pila está vacía
	 */
	public Integer pop() {
		Integer topValue = obtenerElementoTop();
		/*
		 * Se sobreescribe el nodo en la cima por el siguiente en la pila y se resta 1
		 * al número de elementos en la pila
		 */
		if (top != null) {
			top = top.next;
			size--;
		}
		return topValue;
	}

	/**
	 * Devuelve el elemento situado en la cima sin extraerlo de la pila.
	 *
	 * @return {@link Integer} el elemento de la cima, o null si la pila está vacía
	 */
	public Integer top() {
		return obtenerElementoTop();
	}

	/**
	 * Devuelve el número de elementos de la pila.
	 *
	 * @return número de elementos
	 */
	public int size() {
		return size;
	}

	/**
	 * Comprueba si un elemento está en la pila.
	 *
	 * @param elemento, elemento que se busca
	 * @return True si el elemento está en la pila, False en caso contrario
	 */
	public boolean search(Integer elemento) {
		Node actualIteracion = top;
		while (actualIteracion != null) {
			/*
			 * Se comprueba si el valor actual de la iteración es igual al elemento que se
			 * está comprobando
			 */
			if (mismoValor(actualIteracion.value, elemento)) {
				return true;
			}
			actualIteracion = actualIteracion.next;
		}
		return false;
	}

	/**
	 * Obtiene y devuelve el elemento en la cima de la pila.
	 *
	 * @return {@link Integer} elemento en la cima, o null si está vacía la pila.
	 */
	private Integer obtenerElementoTop() {
		if (top == null) {
			return null;
		}
		return top.value;
	}

	/**
	 * Devuelve el contenido de la pila ordenado desde la cima hasta la base, por
	 * ejemplo [30, 20, 10].
	 *
	 * @return contenido de la pila, o "Empty stack" si está vacía
	 */
	@Override
	public String toString() {
		if (size == 0) {
			return "Empty stack";
		}
		StringBuilder stringbuilder = new StringBuilder("[");
		Node actual = top;
		while (actual != null) {
			stringbuilder.append(actual.value);
			if (actual.next != null) {
				stringbuilder.append(", ");
			}
			actual = actual.next;
		}
		stringbuilder.append("]");
		return stringbuilder.toString();
	}

	/**
	 * Compara dos Integer por su valor con equals. Admite null en cualquiera de los
	 * dos sin lanzar excepción.
	 * 
	 * @return True si los valores son iguales, False en caso contrario. Si ambos
	 *         son null, devuelve True.
	 */
	private static boolean mismoValor(Integer a, Integer b) {
		if (a == null) {
			return b == null;
		}
		return a.equals(b);
	}

}
