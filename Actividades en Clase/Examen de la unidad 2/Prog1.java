package EXAMEN_SEGUNDO_PARCIAL;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
public class Prog1 {
	public static void main(String[] args) throws IOException {
		BufferedReader leer = new BufferedReader(new InputStreamReader(System.in));
		String[][] Productos = new String[10][4];
		int i;
		for (i = 0; i < 10; i++) {
			System.out.println("Producto " + (i + 1));
			System.out.print("Codigo: ");
			Productos[i][0] = leer.readLine();
			System.out.print("Nombre: ");
			Productos[i][1] = leer.readLine();
			System.out.print("Precio: ");
			Productos[i][2] = leer.readLine();
			System.out.print("Cantidad: ");
			Productos[i][3] = leer.readLine();
		}
		int stockTotal = 0;
		int productosAgotados = 0;
		int mayorStock = Integer.parseInt(Productos[0][3]);
		String codigoMayor = Productos[0][0];
		int cantidad;
		for (i = 0; i < 10; i++) {
			cantidad = Integer.parseInt(Productos[i][3]);
			stockTotal = stockTotal + cantidad;
			if (cantidad == 0) {
				productosAgotados = productosAgotados + 1;
			}
			if (cantidad > mayorStock) {
				mayorStock = cantidad;
				codigoMayor = Productos[i][0];
			}
		}
		System.out.println("Stock Total = " + stockTotal);
		System.out.println("Productos Agotados = " + productosAgotados);
		System.out.println("Mayor Stock = " + mayorStock);
		System.out.println("Codigo Mayor Stock = " + codigoMayor);
	}
}