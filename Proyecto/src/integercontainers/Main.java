package integercontainers;

/**
 * Programa de pruebas de IntegerStack e Integercola.
 * <p>
 * Cada prueba muestra por consola su identificador (P = pila, C = cola), qué se
 * prueba, el resultado esperado y el obtenido, y si es correcta (OK) o no
 * (FALLO). Al final se muestra un resumen. Los identificadores coinciden con
 * los del documento Plan_de_Pruebas.md.
 */
public class Main {

	private static int pruebasCorrectas = 0;
	private static int pruebasTotales = 0;

	public static void main(String[] args) {
		pruebasDePila();
		pruebasDeCola();
		printTituloBloque("RESUMEN: " + pruebasCorrectas + " de " + pruebasTotales + " pruebas superadas");
	}

	/**
	 * Pruebas de la pila (IntegerStack).
	 */
	private static void pruebasDePila() {
		printTituloBloque("PRUEBAS DE LA PILA (IntegerStack)");
		IntegerStack pila = new IntegerStack();

		printSubtituloPrueba("Pila recién creada (vacía)");
		comprobarResultado("P01", "toString() de una pila vacía", "Empty stack", pila.toString());
		comprobarResultado("P02", "size() de una pila vacía", 0, pila.size());
		comprobarResultado("P03", "pop() de una pila vacía devuelve null", null, pila.pop());
		comprobarResultado("P04", "top() de una pila vacía devuelve null", null, pila.top());
		comprobarResultado("P05", "search(10) en una pila vacía", false, pila.search(10));

		printSubtituloPrueba("Apilar 10, 20 y 30");
		pila.push(10);
		pila.push(20);
		pila.push(30);
		comprobarResultado("P06", "toString() muestra desde la cima", "[30, 20, 10]", pila.toString());
		comprobarResultado("P07", "size() tras apilar 3 elementos", 3, pila.size());
		comprobarResultado("P08", "top() devuelve el último apilado", 30, pila.top());
		comprobarResultado("P09", "top() no extrae: size() sigue igual", 3, pila.size());

		printSubtituloPrueba("Buscar elementos");
		comprobarResultado("P10", "search(30): elemento en la cima", true, pila.search(30));
		comprobarResultado("P11", "search(20): elemento en medio", true, pila.search(20));
		comprobarResultado("P12", "search(10): elemento en la base", true, pila.search(10));
		comprobarResultado("P13", "search(99): elemento que no está", false, pila.search(99));

		printSubtituloPrueba("Comparación con equals (valores mayores que 127)");
		Integer stored = Integer.valueOf(1000);
		Integer searched = Integer.valueOf(1000); // otro objeto con el mismo valor
		pila.push(stored);
		System.out.println("    Info: stored == searched -> " + (stored == searched)
				+ " (por eso no se puede usar ==), stored.equals(searched) -> " + stored.equals(searched));
		comprobarResultado("P14", "search(1000) con un objeto Integer distinto", true, pila.search(searched));

		printSubtituloPrueba("Desapilar (orden LIFO)");
		comprobarResultado("P15", "pop() devuelve el último apilado", 1000, pila.pop());
		comprobarResultado("P16", "size() baja tras pop()", 3, pila.size());
		comprobarResultado("P17", "search(1000) tras desapilarlo", false, pila.search(1000));
		comprobarResultado("P18", "1er pop() del resto", 30, pila.pop());
		comprobarResultado("P19", "2do pop() del resto", 20, pila.pop());
		comprobarResultado("P20", "3er pop() del resto", 10, pila.pop());

		printSubtituloPrueba("Pila vaciada");
		comprobarResultado("P21", "toString() tras vaciarla", "Empty stack", pila.toString());
		comprobarResultado("P22", "size() tras vaciarla", 0, pila.size());
		comprobarResultado("P23", "pop() tras vaciarla devuelve null", null, pila.pop());
		comprobarResultado("P24", "size() no baja de 0", 0, pila.size());

		printSubtituloPrueba("Reutilizar la pila tras vaciarla");
		pila.push(5);
		comprobarResultado("P25", "top() tras apilar 5", 5, pila.top());
		comprobarResultado("P26", "toString() con un solo elemento", "[5]", pila.toString());

		printSubtituloPrueba("Valores null (no deben lanzar excepción)");
		comprobarResultado("P27", "search(null) sin ningún null apilado", false, pila.search(null));
		pila.push(null);
		comprobarResultado("P28", "push(null) cuenta como elemento", 2, pila.size());
		comprobarResultado("P29", "search(null) con un null apilado", true, pila.search(null));
		comprobarResultado("P30", "toString() con un null", "[null, 5]", pila.toString());
		comprobarResultado("P31", "pop() extrae el null de la cima", null, pila.pop());
		comprobarResultado("P32", "size() tras extraer el null", 1, pila.size());
		comprobarResultado("P33", "top() tras extraer el null", 5, pila.top());
	}

	/**
	 * Pruebas de la cola (IntegerQueue).
	 */
	private static void pruebasDeCola() {
		printTituloBloque("PRUEBAS DE LA COLA (IntegerQueue)");
		IntegerQueue cola = new IntegerQueue();

		printSubtituloPrueba("Cola recién creada (vacía)");
		comprobarResultado("C01", "toString() de una cola vacía", "Empty queue", cola.toString());
		comprobarResultado("C02", "size() de una cola vacía", 0, cola.size());
		comprobarResultado("C03", "remove() de una cola vacía devuelve null", null, cola.remove());
		comprobarResultado("C04", "seek() de una cola vacía devuelve null", null, cola.seek());
		comprobarResultado("C05", "search(10) en una cola vacía", false, cola.search(10));

		printSubtituloPrueba("Insertar 10, 20 y 30");
		cola.insert(10);
		cola.insert(20);
		cola.insert(30);
		comprobarResultado("C06", "toString() muestra desde la cabecera", "[10, 20, 30]", cola.toString());
		comprobarResultado("C07", "size() tras insertar 3 elementos", 3, cola.size());
		comprobarResultado("C08", "seek() devuelve el primero insertado", 10, cola.seek());
		comprobarResultado("C09", "seek() no extrae: size() sigue igual", 3, cola.size());

		printSubtituloPrueba("Buscar elementos");
		comprobarResultado("C10", "search(10): elemento en la cabecera", true, cola.search(10));
		comprobarResultado("C11", "search(20): elemento en medio", true, cola.search(20));
		comprobarResultado("C12", "search(30): elemento al final", true, cola.search(30));
		comprobarResultado("C13", "search(99): elemento que no está", false, cola.search(99));

		printSubtituloPrueba("Comparación con equals (valores mayores que 127)");
		Integer stored = Integer.valueOf(1000);
		Integer searched = Integer.valueOf(1000); // otro objeto con el mismo valor
		cola.insert(stored);
		comprobarResultado("C14", "search(1000) con un objeto Integer distinto", true, cola.search(searched));

		printSubtituloPrueba("Extraer (orden FIFO)");
		comprobarResultado("C15", "remove() devuelve el primero insertado", 10, cola.remove());
		comprobarResultado("C16", "size() baja tras remove()", 3, cola.size());
		comprobarResultado("C17", "search(10) tras extraerlo", false, cola.search(10));
		comprobarResultado("C18", "seek() es ahora el segundo insertado", 20, cola.seek());
		comprobarResultado("C19", "1er remove() del resto", 20, cola.remove());
		comprobarResultado("C20", "2do remove() del resto", 30, cola.remove());
		comprobarResultado("C21", "3er remove() del resto (el último)", 1000, cola.remove());

		printSubtituloPrueba("Cola vaciada");
		comprobarResultado("C22", "toString() tras vaciarla", "Empty queue", cola.toString());
		comprobarResultado("C23", "size() tras vaciarla", 0, cola.size());
		comprobarResultado("C24", "remove() tras vaciarla devuelve null", null, cola.remove());
		comprobarResultado("C25", "size() no baja de 0", 0, cola.size());

		printSubtituloPrueba("Reutilizar la cola tras vaciarla (comprueba que tail se reinició)");
		cola.insert(7);
		cola.insert(8);
		comprobarResultado("C26", "toString() tras insertar 7 y 8", "[7, 8]", cola.toString());
		comprobarResultado("C27", "seek() tras reutilizarla", 7, cola.seek());
		comprobarResultado("C28", "search(8): el último insertado es accesible", true, cola.search(8));

		printSubtituloPrueba("Valores null (no deben lanzar excepción)");
		comprobarResultado("C29", "search(null) sin ningún null insertado", false, cola.search(null));
		cola.insert(null);
		comprobarResultado("C30", "insert(null) cuenta como elemento", 3, cola.size());
		comprobarResultado("C31", "search(null) con un null insertado", true, cola.search(null));
		comprobarResultado("C32", "toString() con un null", "[7, 8, null]", cola.toString());
		comprobarResultado("C33", "remove() devuelve 7", 7, cola.remove());
		comprobarResultado("C34", "remove() devuelve 8", 8, cola.remove());
		comprobarResultado("C35", "remove() extrae el null de la cabecera", null, cola.remove());
		comprobarResultado("C36", "toString() tras extraer el null", "Empty queue", cola.toString());
	}

	/**
	 * Compara el resultado esperado con el obtenido, lo muestra por consola y
	 * actualiza los contadores de pruebas.
	 */
	private static void comprobarResultado(String id, String descripcion, Object valorEsperado, Object valorObtenido) {
		pruebasTotales++;
		boolean ok = (valorEsperado == null) ? valorObtenido == null : valorEsperado.equals(valorObtenido);
		if (ok) {
			pruebasCorrectas++;
		}
		System.out.println("[" + (ok ? "OK" : "FALLO") + "] " + id + " " + descripcion + " -> esperado: "
				+ valorEsperado + " | obtenido: " + valorObtenido);
	}

	/**
	 * Método para dibujar en consola un título en formato:
	 * <p>
	 * ==================================================
	 * </p>
	 * <p>
	 * Titulo
	 * </p>
	 * <p>
	 * ==================================================
	 * </p>
	 * 
	 */
	private static void printTituloBloque(String titulo) {
		System.out.println();
		System.out.println("==================================================");
		System.out.println(titulo);
		System.out.println("==================================================");
	}

	/**
	 * Método para dibujar en consola un título en formato:
	 * <p>
	 * --- Titulo ---
	 * </p>
	 */
	private static void printSubtituloPrueba(String titulo) {
		System.out.println();
		System.out.println("--- " + titulo + " ---");
	}
}
