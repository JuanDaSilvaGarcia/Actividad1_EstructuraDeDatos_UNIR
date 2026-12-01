package integercontainers;

/**
 * Cola dinámica, estructura FIFO: el primero en entrar es el primero en salir.
 * Almacena elementos de tipo Integer.
 */
public class IntegerQueue {

	/**
	 * Nodo de la cola: guarda un valor y la referencia al nodo que va detrás.
	 */
	private static class Node {
		Integer value;
		Node next;

		Node(Integer value) {
			this.value = value;
			this.next = null;
		}
	}

	/**
	 * Primer elemento de la cola
	 */
	private Node head;

	/**
	 * Último elemento de la cola
	 */
	private Node tail;

	/** Número de elementos de la cola */
	private int size;

	/**
	 * Constructor que crea una cola vacía.
	 */
	public IntegerQueue() {
		head = null;
		tail = null;
		size = 0;
	}

	/**
	 * Inserta el elemento pasado como parámetro al final de la cola.
	 *
	 * @param elemento, elemento que se inserta
	 */
	public void insert(Integer elemento) {
		Node nodoNuevo = new Node(elemento);
		if (head == null) {
			/* Cuando la cola está vacía, el nuevo nodo es también el primero */
			head = nodoNuevo;
		} else {
			/*
			 * Cuando la cola ya tiene elementos , se enlaza detrás del último
			 */
			tail.next = nodoNuevo;
		}
		/* Un nuevo nodo siempre se convierte en el último de la cola */
		tail = nodoNuevo;
		size++;
	}

	/**
	 * Extrae el elemento situado en la cabecera de la cola y lo devuelve.
	 *
	 * @return {@link Integer} el elemento de la cabecera, o null si la cola está
	 *         vacía
	 */
	public Integer remove() {
		Integer headValue = obtenerElementoPrimero();
		/*
		 * Se sobreescribe el nodo que estaba primero en la cola por el siguiente
		 */
		if (head != null) {
			head = head.next;
			if (head == null) {
				/*
				 * Si head.next es null quiere decir que se ha extraído el único elemento que
				 * había en la cola, es decir, el primero, único y último, por lo tanto hay que
				 * actualizar el último también
				 */
				tail = null;
			}
			size--;
		}
		return headValue;
	}

	/**
	 * Devuelve el elemento situado en la cabecera sin extraerlo de la cola.
	 *
	 * @return {@link Integer} el elemento de la cabecera, o null si la cola está
	 *         vacía
	 */
	public Integer seek() {
		return obtenerElementoPrimero();
	}

	/**
	 * Devuelve el número de elementos de la cola.
	 *
	 * @return número de elementos
	 */
	public int size() {
		return size;
	}

	/**
	 * Comprueba si un elemento está en la cola.
	 *
	 * @param elemento, elemento que se busca
	 * @return True si el elemento está en la cola, False en caso contrario
	 */
	public boolean search(Integer elemento) {
		Node actualIteracion = head;
		while (actualIteracion != null) {
			/*
			 * Se comprueba si el valor actual de la iteración es igual al elemento que se
			 * está comprobando si está en la cola
			 */
			if (mismoValor(actualIteracion.value, elemento)) {
				return true;
			}
			actualIteracion = actualIteracion.next;
		}
		return false;
	}

	/**
	 * Obtiene y devuelve el elemento que está primero en la cola.
	 *
	 * @return {@link Integer} elemento de primero en la cola, o null si está vacía
	 *         la cola.
	 */
	private Integer obtenerElementoPrimero() {
		if (head == null) {
			return null;
		}
		return head.value;
	}

	/**
	 * Devuelve el contenido de la cola en orden desde la cabecera hasta el final,
	 * por ejemplo [10, 20, 30].
	 *
	 * @return contenido de la cola, o "Empty queue" si está vacía
	 */
	@Override
	public String toString() {
		if (size == 0) {
			return "Empty queue";
		}
		StringBuilder sb = new StringBuilder("[");
		Node current = head;
		while (current != null) {
			sb.append(current.value);
			if (current.next != null) {
				sb.append(", ");
			}
			current = current.next;
		}
		sb.append("]");
		return sb.toString();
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
