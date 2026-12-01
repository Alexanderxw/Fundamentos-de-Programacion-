package EXAMEN_SEGUNDO_PARCIAL;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
public class Prog2 {
	public static void main(String[] args) throws IOException {
		String[] opciones = {"Productos", "Punto de Venta", "Inventario", "Ventas", "Salida"};
		int op = 0;
		while (op != 5) {
			MostrarMenu(opciones);
			op = LeerOpcion();
			EjecutarOpcion(op);
		}
	}
	public static void MostrarMenu(String opciones[]) {
		System.out.println("************************************");
		System.out.println("TIENDA DE ABARROTES LA PEQUEÑA");
		System.out.println("************************************");
		int i;
		for (i = 0; i < opciones.length; i++) {
			System.out.println((i + 1) + ". " + opciones[i]);
		}
	}
	public static int LeerOpcion() throws IOException {
		BufferedReader leer = new BufferedReader(new InputStreamReader(System.in));
		int op = 0;
		boolean valido = false;
		String texto;
		while (!valido) {
			System.out.print("Seleccione una opcion: ");
			texto = leer.readLine();
			if (texto == null || texto.trim().isEmpty()) {
				System.out.println("Error: La opcion no puede estar vacia.");
			} else {
				try {
					op = Integer.parseInt(texto.trim());
					if (op >= 1 && op <= 5) {
						valido = true;
					} else {
						System.out.println("Error: Opcion fuera de rango.");
					}
				} catch (NumberFormatException e) {
					System.out.println("Error: Ingrese un numero valido.");
				}
			}
		}
		return op;
	}
	public static void EjecutarOpcion(int op) {
		if (op == 1) {
			System.out.println("Menu Productos");
		} else if (op == 2) {
			System.out.println("Menu Punto de Venta");
		} else if (op == 3) {
			System.out.println("Menu Inventario");
		} else if (op == 4) {
			System.out.println("Menu Ventas");
		} else if (op == 5) {
			System.out.println("Salida del Sistema");
		}
	}
}
