package ejercicioAvionesResuelto;

import java.util.Arrays;
import java.util.Scanner;


public class Aviones {
	
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {

		Object[][] avion = cargarAvion();
		
//		mostrarAvion(avion);
//		
//		for (int i = 0; i < 5; i++) {
//			System.out.println();
//		}
		
		Object[][] avion2 = avionOrdenado(avion);
		
		System.out.println(Arrays.deepToString(avion2));
	}

	/**
	 * Creo el metodo cargar avion
	 * 
	 * @param sc
	 * @return un array avion
	 */
	static Object[][] cargarAvion() {

		// Pedimos el numero de categorias
		int categorias = pedirNumero("Introduce el numero de categorias");

		// Creo el objeto avion el cual sera un array de dos dimensiones la primera
		// dimension tendra tantas filas como categorias
		Object[][] avion = new Object[categorias][];

		// Recorremos el array y dentro de cada fila creamos un array de por el momento
		// 2 columnas
		for (int i = 0; i < avion.length; i++) {

			// En cada fila del array creo un nuevo array de objetos
			Object[] filaAvion = new Object[2];

			// Inicio la variable tipo de categoria
			int tipoCategoria = 0;

			// Pido el tipo de categoria para cada fila, mientras que sea distinto de
			// uno o de cero
			do {
				tipoCategoria = pedirNumero("Introduce categoria 0 = Pasajero y 1 = Mercancia");
			} while (tipoCategoria < 0 || tipoCategoria > 1);

			// A esa fila a la posicion cero le doy el valor guardado en el tipoCategoria
			filaAvion[0] = tipoCategoria == 0 ? false : true;
			
			// Pedimos el nombre de la clase
			filaAvion[1] = pedirCadena();
			
			//Pedimos numeros hasta que introduzcamos 1 o 1000 y lo guardamos en 
			//un array nuevo con la longitud del array anterior mas 1
			int numeroIntroducido = 0;
			int numeroAnterior = 0;
			do {
				numeroIntroducido = pedirNumero("Introduce un numero entre " + (numeroAnterior + 1) + " y 1000");
				
				if (numeroIntroducido > numeroAnterior && numeroIntroducido <= 1000) {
					
					filaAvion = Arrays.copyOf(filaAvion, filaAvion.length +1);
					filaAvion[filaAvion.length -1] = numeroIntroducido;
					numeroAnterior = numeroIntroducido;
					
				}

			} while (!(numeroIntroducido == 0|| numeroIntroducido == 1000));
			
			//Al array i le añadimos el array fila avion
			avion[i] = filaAvion;
		}

		return avion;

	}

	/**
	 * Metodo para pedir un numero junto con un mensaje
	 * 
	 * @param sc
	 * @param mensaje
	 * @return
	 */
	static int pedirNumero( String mensaje) {
		
		System.out.println(mensaje);
		boolean numeroIncorrecto = true;
		int numero = 0;

		do {
			try {
				numero = sc.nextInt();
				numeroIncorrecto = false;

			} catch (Exception e) {
				System.out.println("Introduce un numero de nuevo: ");
				sc.nextLine();
			}
		} while (numeroIncorrecto);
		
		sc.nextLine();
		
		return numero;
	}
	
	/**
	 * Creo un metodo para pedir cadena
	 * @return
	 */
	static String pedirCadena() {
		
		System.out.println("Intrduce el nombre");
		
		String cadena = sc.nextLine();
		
		return cadena;
	}
	
	/**
	 * Metodo para mostrar las categorias del avion
	 * @param avion
	 */
	static void mostrarAvion(Object[][] avion) {
		
		System.out.println("********************************");
		System.out.println("********Mostrar Carga***********");
		
		for (int i = 0; i < avion.length; i++) {
			System.out.println(Arrays.toString(avion[i]));
		}
		
	}
	
	/**
	 * Metodo para crear un nuevo array de objetos ordenado
	 * @param avion
	 * @return
	 */
	public static Object[][] avionOrdenado(Object[][] avion) {
		int numeroTotalPasajeros = 0;
		int numeroTotalMercancia = 0;
		for (int i = 0; i < avion.length; i++) {
			if ((boolean) avion[i][0]) {
				numeroTotalMercancia += avion[i].length - 2;
			} else {
				numeroTotalPasajeros += avion[i].length - 2;
			}
		}
		Object[] arrayPasajeros = new Object[numeroTotalPasajeros];
		Object[] arrayMercancias = new Object[numeroTotalMercancia];
		int indiceMercancias = 0;
		int indicePasajeros = 0;

		for (int i = 0; i < avion.length; i++) {
			for (int j = 2; j < avion[i].length; j++) {
				if ((boolean) avion[i][0]) {
					arrayMercancias[indiceMercancias++] = avion[i][j];
				} else {
					arrayPasajeros[indicePasajeros++] = avion[i][j];
				}
			}
		}
		
//		ordenarArray(arrayPasajeros);
//		ordenarArray(arrayMercancias);
		ordenarArrayDescendente(arrayPasajeros);
		ordenarArrayDescendente(arrayMercancias);
		
		
		Object[][] avionNuevo = {arrayPasajeros, arrayMercancias };
		return avionNuevo;
	}
	
	/**
	 * Metodo para ordenar array con metodo burbuja
	 * @param arrayOrdenar
	 */
	public static void ordenarArray(Object[] arrayOrdenar){
		
		for (int i = 0; i < arrayOrdenar.length; i++) {
			for (int j = 0; j < arrayOrdenar.length - i -1; j++) {
				if ((int)arrayOrdenar[j] > (int)arrayOrdenar[j +1]) {
					Object a = arrayOrdenar[j];
					arrayOrdenar[j] = arrayOrdenar[j + 1];
					arrayOrdenar[j+1] = a;
				}
			}
		}
		
	}
	
	/**
	 * 
	 * @param arrayOrdenar
	 */
	public static void ordenarArrayDescendente(Object[] arrayOrdenar){
		
		for (int i = 0; i < arrayOrdenar.length; i++){ 
			for (int j = arrayOrdenar.length -1 ; j > i; j--){
				if ((int)arrayOrdenar[j] > (int)arrayOrdenar[j - 1]){
                    Object a=arrayOrdenar[j];       
                    arrayOrdenar[j]=arrayOrdenar[j -1];
                    arrayOrdenar[j - 1]=a;
				}
			}
		}
	}
	
	
	
	

}
